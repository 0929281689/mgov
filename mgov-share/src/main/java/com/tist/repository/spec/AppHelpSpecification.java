package com.tist.repository.spec;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Join;
import javax.persistence.criteria.JoinType;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.springframework.data.jpa.domain.Specification;

import com.tist.domain.AppHelp;
import com.tist.domain.AppHelpStatus;
import com.tist.domain.AppType;
import com.tist.domain.CountryCode;
import com.tist.domain.Gender;
import com.tist.domain.QuestionnaireAnswer;
import com.tist.domain.QuestionnaireFeedback;
import com.tist.domain.QuestionnaireOption;
import com.tist.domain.User;

/**
 * 納管AppHelp統計查詢
 * 
 * @author Franky
 */
public interface AppHelpSpecification {

    /**
     * 基本查詢
     * 
     * @param condition
     * @return
     */
    public static Specification<AppHelp> base(Condition condition) {
        return new BaseSpecification(condition);
    }

    /**
     * 案件量化統計表的明細查詢
     * 
     * @param condition
     * @return
     */
    public static Specification<AppHelp> lazy(Condition condition) {
        return new LazySpecification(condition);
    }

    /**
     * 儀表板統計
     * 
     * @param condition
     * @return
     */
    public static Specification<AppHelp> statistics(Condition condition) {
        return new StatisticsSpecification(condition);
    }

    /**
     * 儀表板全部平均滿意度
     * 
     * @param condition
     * @return
     */
    public static Specification<AppHelp> allTimeAvgSatisfaction(Condition condition) {
        return new AllTimeAvgSatisfactionSpecification(condition);
    }

    /**
     * 查詢樣板
     * 
     * @author Franky
     */
    public static class BaseSpecification implements Specification<AppHelp> {

        private Condition condition;

        protected Join<AppHelp, QuestionnaireFeedback> feedback;
        protected Join<QuestionnaireFeedback, QuestionnaireAnswer> answers;
        protected Join<QuestionnaireAnswer, QuestionnaireOption> options;

        BaseSpecification(Condition condition) {
            this.condition = condition;
        }

        protected void buildSelect(
            Root<AppHelp> root,
            CriteriaQuery<?> query,
            CriteriaBuilder builder) {
            query.distinct(true);
        }

        /**
         * @formatter:off
         * 
         * SELECT t.status,COUNT(DISTINCT t),AVG(o.score) FROM AppHelp t
         * LEFT JOIN t.feedback f
         * LEFT JOIN f.answers a
         * LEFT JOIN a.options o
         * WHERE (t.appDate BETWEEN :appStart AND :appStop
         *     OR t.districtCloseDate IS NULL
         * )
         * [... AND others]
         * GROUP BY t.status
         * 
         * @formatter:on
         */
        @Override
        public Predicate toPredicate(
            Root<AppHelp> root,
            CriteriaQuery<?> query,
            CriteriaBuilder builder) {

            feedback = root.join("feedback", JoinType.LEFT);
            answers = feedback.join("answers", JoinType.LEFT);
            options = answers.join("options", JoinType.LEFT);

            buildSelect(root, query, builder);
            List<Predicate> predicates = new ArrayList<>();

            if (condition.getAppStart() != null && condition.getAppStop() != null) {
                Predicate appDateBetween = builder.between(
                    root.get("appDate"),
                    condition.getAppStart(),
                    condition.getAppStop());
                Predicate closeDateIsNull = builder.isNull(root.get("districtCloseDate"));
                predicates.add(builder.or(appDateBetween, closeDateIsNull));

            }

            if (!condition.getTowns().isEmpty()) {
                predicates.add(root.get("caseTown").in(condition.getTowns()));
            }

            if (condition.getOfficer() != null) {
                Predicate firstOfficer = builder
                    .equal(root.get("firstOfficer"), condition.getOfficer());
                Predicate middleOfficer = builder
                    .equal(root.get("middleOfficer"), condition.getOfficer());
                predicates.add(builder.or(firstOfficer, middleOfficer));
            }

            if (!condition.getStatuses().isEmpty()) {
                predicates.add(root.get("status").in(condition.getStatuses()));
            }

            if (condition.getAborigine() != null) {
                predicates.add(
                    builder.equal(
                        root.get("appPerson").get("aborigine"),
                        condition.getAborigine()));
            }

            if (!condition.getGenders().isEmpty()) {
                predicates
                    .add(root.get("appPerson").get("gender").in(condition.getGenders()));
            }

            if (condition.getStartAge() != null) {
                LocalDate startDate = LocalDate.now().minusYears(condition.getStartAge());
                predicates.add(
                    builder.lessThanOrEqualTo(
                        root.get("appPerson").get("birthday"),
                        startDate));
            }

            if (condition.getStopAge() != null) {
                LocalDate stopDate = LocalDate.now().minusYears(condition.getStopAge());
                predicates.add(
                    builder.greaterThanOrEqualTo(
                        root.get("appPerson").get("birthday"),
                        stopDate));
            }

            return builder.and(predicates.toArray(new Predicate[] {}));
        }

    }

    /**
     * 統計各案件狀態的件數與平均滿意度
     * 
     * @author Franky
     */
    public static class StatisticsSpecification extends BaseSpecification {
        StatisticsSpecification(Condition condition) {
            super(condition);
        }

        @Override
        protected void buildSelect(
            Root<AppHelp> root,
            CriteriaQuery<?> query,
            CriteriaBuilder builder) {
            query.multiselect(
                root.get("status"),
                builder.countDistinct(root),
                builder.avg(options.get("score")));
            query.groupBy(root.get("status"));
        }
    }

    /**
     * 統計全部案件的平均滿意度
     * 
     * @author Franky
     *
     */
    public static class AllTimeAvgSatisfactionSpecification extends BaseSpecification {

        AllTimeAvgSatisfactionSpecification(Condition condition) {
            super(condition);
        }

        @Override
        protected void buildSelect(
            Root<AppHelp> root,
            CriteriaQuery<?> query,
            CriteriaBuilder builder) {
            query.multiselect(builder.avg(options.get("score")));
        }
    }

    /**
     * 報表專用
     * 
     * @author Franky
     */
    public static class LazySpecification extends BaseSpecification {

        LazySpecification(Condition condition) {
            super(condition);
        }

        @Override
        protected void buildSelect(
            Root<AppHelp> root,
            CriteriaQuery<?> query,
            CriteriaBuilder builder) {
            query.multiselect(
                root.get("appDate"),
                root.get("appPerson").get("name"),
                root.get("appPerson").get("personId"),
                root.get("appType"),
                root.get("status"),
                root.get("caseTown").get("name"),
                root.get("districtCloseDate"),
                builder.avg(options.get("score")));
            query.groupBy(
                root.get("appDate"),
                root.get("appPerson").get("name"),
                root.get("appPerson").get("personId"),
                root.get("appType"),
                root.get("status"),
                root.get("caseTown").get("name"),
                root.get("districtCloseDate"));
        }
    }

    /**
     * 查詢條件
     * 
     * @author Franky
     */
    public static class Condition {

        /** 申請日期(起) */
        private LocalDate appStart;

        /** 申請日期(起) */
        private LocalDate appStop;

        /** 案件所屬鄉鎮 */
        private List<CountryCode> towns = new ArrayList<>();

        /** 承辦人員 */
        private User officer;

        /** 案件/審核狀態 */
        private List<AppHelpStatus> statuses = new ArrayList<>();

        /** 業務類別 */
        private AppType appType;

        /** 是否為原住民 */
        private Boolean aborigine;

        /** 性別 */
        private List<Gender> genders = new ArrayList<>();

        /** 開始年齡 */
        private Integer startAge;

        /** 結束年齡 */
        private Integer stopAge;

        public LocalDate getAppStart() {
            return appStart;
        }

        public void setAppStart(LocalDate appStart) {
            this.appStart = appStart;
        }

        public LocalDate getAppStop() {
            return appStop;
        }

        public void setAppStop(LocalDate appStop) {
            this.appStop = appStop;
        }

        public List<CountryCode> getTowns() {
            return towns;
        }

        public void setTowns(List<CountryCode> towns) {
            this.towns = towns;
        }

        public User getOfficer() {
            return officer;
        }

        public void setOfficer(User officer) {
            this.officer = officer;
        }

        public List<AppHelpStatus> getStatuses() {
            return statuses;
        }

        public void setStatuses(List<AppHelpStatus> statuses) {
            this.statuses = statuses;
        }

        public AppType getAppType() {
            return appType;
        }

        public void setAppType(AppType appType) {
            this.appType = appType;
        }

        public Boolean getAborigine() {
            return aborigine;
        }

        public void setAborigine(Boolean aborigine) {
            this.aborigine = aborigine;
        }

        public List<Gender> getGenders() {
            return genders;
        }

        public void setGenders(List<Gender> genders) {
            this.genders = genders;
        }

        public Integer getStartAge() {
            return startAge;
        }

        public void setStartAge(Integer startAge) {
            this.startAge = startAge;
        }

        public Integer getStopAge() {
            return stopAge;
        }

        public void setStopAge(Integer stopAge) {
            this.stopAge = stopAge;
        }

    }
}
