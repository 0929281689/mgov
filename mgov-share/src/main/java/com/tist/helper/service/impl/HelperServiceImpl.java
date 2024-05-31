package com.tist.helper.service.impl;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tist.bean.HelperConditionVO;
import com.tist.bean.HelperConfigVO;
import com.tist.bean.HelperCriteriaVO;
import com.tist.bean.HelperWelfareVO;
import com.tist.domain.HelperCondition;
import com.tist.domain.HelperConfig;
import com.tist.domain.HelperWelfare;
import com.tist.helper.repository.HelperConfigRepository;
import com.tist.helper.repository.HelperWelfareRepository;
import com.tist.helper.service.HelperService;
import com.tist.util.StringHelper;

@Service
public class HelperServiceImpl implements HelperService {

	private static final Logger LOGGER = LoggerFactory.getLogger(HelperServiceImpl.class);

	@Autowired
	private HelperWelfareRepository repository;

	@Autowired
	private HelperConfigRepository configRepository;

	@Autowired
	private HelperConfigVO config;

	@Override
	public List<HelperWelfare> getActiveWelfares() {
		List<HelperWelfare> welfares = repository.findByStatusOrderByNoAsc(ACTIVE_STATUS);
		if ((null != welfares) && (!welfares.isEmpty())) {
			for (HelperWelfare welfare : welfares) {
				LOGGER.debug("*** HelperWelfare.getHelperConditions: {} ***", welfare.getConditions().size());
				LOGGER.debug("*** HelperWelfare.getHelperPayments: {} ***", welfare.getPayments().size());
				LOGGER.debug("*** HelperWelfare.getHelperAttachments: {} ***", welfare.getAttachments().size());
			}
		}
		return welfares;
	}

	@Override
	public List<HelperConfig> getConfigs() {
		return configRepository.findConfigs();
	}

	private String formatNumber(int number) {
		return NumberFormat.getNumberInstance(Locale.US).format(number);
	}

	static final String[] WELFARE_IGNORE_FIELDS = { "conditions" };

	private static final char PERSONAL_PROPERTY = 'P';
	private static final char REAL_PROPERTY = 'R';
	private static final char IDENTITY = 'I';
	private static final char INCOME = 'N';
	private static final char AGE = 'A';
	private static final char REGISTER = 'H';
	private static final char DECLARATION = 'D';
	private static final char BORN = 'B';
	private static final char LIVING = 'L';
	private static final char NURSING = 'U';
	private static final char HOSPITALIZED = 'O';
	private static final char PLACEMENT = 'C';
	private static final char REFERRAL = 'F';
	private static final char TEXTONLY = 'X';

	private static final String DEFAULT_GROUP_SUFFIX = ".0";

	@Override
	public List<HelperWelfareVO> getRecomendation(HelperCriteriaVO criteria) {

		if (null == criteria)
			return null;

		config.load(this.getConfigs());

		List<HelperWelfare> availibleWelfares = this.getActiveWelfares();
		List<HelperWelfareVO> checkedWelfares = new ArrayList<HelperWelfareVO>();

		if ((null != availibleWelfares) && (!availibleWelfares.isEmpty())) {

			boolean checked, groupChecked, checkingAll;
			TreeMap<String, TreeMap<String, HelperCondition>> welfareConditionMap = new TreeMap<String, TreeMap<String, HelperCondition>>();
			String groupNo;
			HelperWelfareVO welfareVO;
			HelperConditionVO conditionVO;

			for (HelperWelfare welfare : availibleWelfares) {

				welfareVO = new HelperWelfareVO();
				BeanUtils.copyProperties(welfare, welfareVO, WELFARE_IGNORE_FIELDS);

				if ((null != welfare.getConditions()) && (!welfare.getConditions().isEmpty())) {

					for (HelperCondition condition : welfare.getConditions()) {
						groupNo = (StringHelper.isEmpty(condition.getGroupNo())
								? condition.getNo() + DEFAULT_GROUP_SUFFIX : condition.getGroupNo());
						if (!welfareConditionMap.containsKey(groupNo)) {
							welfareConditionMap.put(groupNo, new TreeMap<String, HelperCondition>());
						}
						welfareConditionMap.get(groupNo).put(condition.getNo(), condition);
					}

					checked = true;
					for (Map.Entry<String, TreeMap<String, HelperCondition>> groupEntry : welfareConditionMap
							.entrySet()) {
						TreeMap<String, HelperCondition> groupConditionMap = groupEntry.getValue();
						groupNo = groupEntry.getKey();
						checkingAll = groupNo.endsWith(DEFAULT_GROUP_SUFFIX);
						groupChecked = checkingAll;
						for (Map.Entry<String, HelperCondition> conditionEntry : groupConditionMap.entrySet()) {
							HelperCondition condition = conditionEntry.getValue();
							conditionVO = checkCondition(config, condition, criteria);
							if (checkingAll) {
								groupChecked = groupChecked && conditionVO.isChecked();
							} else {
								groupChecked = groupChecked || conditionVO.isChecked();
							}
							welfareVO.addConditionVO(conditionVO);
						}
						checked = checked && groupChecked;
						groupConditionMap.clear();
					}
					welfareConditionMap.clear();

					welfareVO.setChecked(checked);
					checkedWelfares.add(welfareVO);

				}
			}
		}

		return checkedWelfares;

	}

	private HelperConditionVO checkCondition(HelperConfigVO config, HelperCondition condition,
			HelperCriteriaVO criteria) {

		HelperConditionVO conditionVO = new HelperConditionVO();

		BeanUtils.copyProperties(condition, conditionVO);
		boolean checked = true;
		String message = null;
		String conditionType = condition.getType();
		String base = condition.getBase();

		switch (conditionType.charAt(0)) {
		case TEXTONLY:
			break;
		case INCOME:
			int income = criteria.getAverageIncome();
			if (!StringHelper.isEmpty(base)) {
				String compareTo1 = condition.getCompareTo1();
				String compareTo2 = condition.getCompareTo2();
				float fromRate1 = condition.getFromRate1().floatValue();
				float toRate1 = condition.getToRate1().floatValue();
				float fromRate2 = condition.getFromRate2().floatValue();
				float toRate2 = condition.getToRate2().floatValue();
				int incomeFrom = 0;
				int incomeTo = 0;
				if (base.equals("AMN")) {
					if (!StringHelper.isEmpty(compareTo1)) {
						int averageMonthlyConsumption = (null != config) ? config.getAverageMonthlyConsumption() : 0;
						int averageMonthlyLowestExpense = (null != config) ? config.getAverageMonthlyLowestExpense()
								: 0;
						if (compareTo1.equals("AMC")) {
							incomeFrom = (int) (averageMonthlyConsumption * fromRate1);
							incomeTo = (int) (averageMonthlyConsumption * toRate1);
						} else if (compareTo1.equals("AMLE")) {
							incomeFrom = (int) (averageMonthlyLowestExpense * fromRate1);
							incomeTo = (int) (averageMonthlyLowestExpense * toRate1);
						}
						checked = (income <= incomeTo);
						//
						if (!StringHelper.isEmpty(compareTo2)) {
							message = String.format("平均每人月收入(%1$s)應介於%2$s ~ %3$s", formatNumber(income),
									formatNumber(incomeFrom), formatNumber(incomeTo));
							if (compareTo2.equals("AMC")) {
								incomeFrom = (int) (averageMonthlyConsumption * fromRate2);
								incomeTo = (int) (averageMonthlyConsumption * toRate2);
							} else if (compareTo2.equals("AMLE")) {
								incomeFrom = (int) (averageMonthlyLowestExpense * fromRate2);
								incomeTo = (int) (averageMonthlyLowestExpense * toRate2);
							}
							checked = checked & ((income >= incomeFrom) && (income <= incomeTo));
							// message = message + String.format("且低於%1$s",
							// formatNumber(incomeTo));
						} else {
							message = String.format("平均每人月收入(%1$s)應低於%2$s", formatNumber(income),
									formatNumber(incomeTo));
						}
					} else {
						checked = (income <= condition.getMaximum());
						message = String.format("平均每人月收入(%1$s)應低於%2$s", formatNumber(income),
								formatNumber(condition.getMaximum()));
					}
				}
			}
			break;
		case PERSONAL_PROPERTY:
			int personalProperty = criteria.getAveragePersonalProperty();
			int maxPersonalProperty = condition.getMaximum();
			checked = (personalProperty <= maxPersonalProperty);
			message = String.format("家戶動產(%1$s)應低於%2$s", formatNumber(personalProperty),
					formatNumber(maxPersonalProperty));
			break;
		case REAL_PROPERTY:
			int familyTotalRealProperty = criteria.getFamilyTotalRealProperty();
			int maxRealProperty = condition.getMaximum();
			checked = (familyTotalRealProperty <= maxRealProperty);
			message = String.format("家戶不動產(%1$s)應低於%2$s", formatNumber(familyTotalRealProperty),
					formatNumber(maxRealProperty));
			break;
		case AGE:
			String ageLowComparison = condition.getAgeLowComparison();
			String ageHighComparison = condition.getAgeHighComparison();
			int ageLow = condition.getAgeLow();
			int ageHigh = condition.getAgeHigh();
			int age = criteria.getAge();
			if (criteria.getAge() >= 0) {
				checked = true;
				message = String.format("年齡(%1d)應", age);
				if ((null != ageLowComparison) && (ageLowComparison.equals("G"))) {
					checked = checked && (age > ageLow);
					message = message + "大於" + ageLow + "歲";
				}
				if ((null != ageLowComparison) && (ageLowComparison.equals("GE"))) {
					checked = checked && (age >= ageLow);
					message = message + "大於等於" + ageLow + "歲";
				}
				if ((null != ageHighComparison) && (ageHighComparison.equals("L"))) {
					checked = checked && (age < ageHigh);
					message = message + "且小於" + ageHigh + "歲";
				}
				if ((null != ageLowComparison) && (ageLowComparison.equals("LE"))) {
					checked = checked && (age <= ageHigh);
					message = message + "且小於等於" + ageHigh + "歲";
				}
			}
			break;
		case IDENTITY:
			if (!StringHelper.isEmpty(condition.getWelfareIdentity())) {
				checked = false;
				if (condition.getWelfareIdentity().indexOf("D") >= 0) {
					checked = criteria.isDisabled();
				} else if (null != criteria.getWelfareIdentity()) {
					checked = (condition.getWelfareIdentity().indexOf(criteria.getWelfareIdentity()) >= 0);
				}
			}
			break;
		case REGISTER:
			checked = criteria.isRegistered();
			// message = "設籍" + systemInfo.getDefaultCityName();
			break;
		case DECLARATION:
			checked = false;
			String type;
			if (StringHelper.isEmpty(base)) {
				LOGGER.debug("The base field is null: " + condition.getDescription());
			} else {
				if (base.indexOf("ACNT") >= 0) {
					// 意外/急難
					String criteriaAccident = criteria.getAccident();
					if (!StringHelper.isEmpty(criteriaAccident)) {
						type = base.substring(base.length() - 1);
						checked = (criteriaAccident.indexOf(type) >= 0);
					}
				} else if (base.indexOf("OACN") >= 0) {
					// 其他意外/急難
					String criteriaOtherAccident = criteria.getOtherAccident();
					if (!StringHelper.isEmpty(criteriaOtherAccident)) {
						type = base.substring(base.length() - 1);
						checked = (criteriaOtherAccident.indexOf(type) >= 0);
					}
				} else if (base.indexOf("TAX") >= 0) {
					// 稅
					String criteriaTax = criteria.getTax();
					if (!StringHelper.isEmpty(criteriaTax)) {
						type = base.substring(base.length() - 1);
						checked = (criteriaTax.indexOf(type) >= 0);
					}
				} else if (base.indexOf("ISRC") >= 0) {
					// 保險
					String criteriaInsurance = criteria.getInsurance();
					if (!StringHelper.isEmpty(criteriaInsurance)) {
						type = base.substring(base.length() - 1);
						checked = (criteriaInsurance.indexOf(type) >= 0);
					}
				} else if (base.indexOf("HAD") >= 0) {
					// 看護
					checked = criteria.isHearingAid();
				} else if (base.indexOf("CNCR") >= 0) {
					// 癌症
					checked = criteria.isWithCancer();
				} else if (base.indexOf("MILS") >= 0) {
					// 中低收入老人生活津貼
					checked = criteria.isMidIncomeLivingSubsidy();
				} else if (base.indexOf("MIDS") >= 0) {
					// 中低收入身心障礙生活津貼
					checked = criteria.isMidIncomeDisabledSubsidy();
				} else if (base.indexOf("RHS") >= 0) {
					// 三年內未接受相關補助 (住宅設施設備改善)
					checked = criteria.isRelatedHouseSubsidy();
				} else if (base.indexOf("DTR") >= 0) {
					// 假牙
					checked = criteria.getDenture() > 0;
				} else if (base.indexOf("LOY") >= 0) {
					// 實際居住超過1年
					checked = criteria.getLivedOverYears() >= 1;
				} else if (base.indexOf("MTRT") >= 0) {
					// 患有失智症、智能障礙、精神異常及有走失傾向、曾走失者或有需求者
					checked = criteria.isMentalRetardation();
				} else if (base.indexOf("HCR") >= 0) {
					// 因無人撫養，日常生活需要他人協助照顧，需予以適當安置者
					checked = criteria.isHelpCare();
				} else if (base.indexOf("IJL") >= 0) {
					// 未入獄服刑、因案羈押或依法拘禁
					checked = !criteria.isInJail();
				} else if (base.indexOf("EPT") >= 0) {
					// 扶養義務之人有疏忽、虐待、遺棄老人等情事，或老人因無人扶養，致有生命、身體之危難等者
					checked = !criteria.isElderlyProtection();
				}
				// 特境
				else if (base.indexOf("RGDS") >= 0) {
					// 尚未設籍之外籍配偶
					checked = criteria.isRegisteredDenizenSpouse();
				} else if (base.indexOf("RGSP") >= 0) {
					// 配偶設籍本縣
					checked = criteria.isRegisteredSpouse();
				} else if (base.indexOf("SPNC") >= 0) {
					String criteriaSpecialEncounter = criteria.getSpecialEncounter();
					if (!StringHelper.isEmpty(criteriaSpecialEncounter)) {
						type = base.substring(base.length() - 1);
						checked = (criteriaSpecialEncounter.indexOf(type) >= 0);
					}
				}
			}
			break;
		case LIVING:
			checked = criteria.isLivingDaysEnough();
			break;
		case BORN:
			checked = criteria.isBornIn();
			break;
		case NURSING:
			checked = criteria.isNursing();
			if (!StringHelper.isEmpty(condition.getWelfareIdentity())) {
				checked = checked && (null != criteria.getWelfareIdentity())
						&& (condition.getWelfareIdentity().indexOf(criteria.getWelfareIdentity()) >= 0);
			}
			break;
		case HOSPITALIZED:
			checked = criteria.isHospitalized();
			if (!StringHelper.isEmpty(condition.getWelfareIdentity())) {
				checked = checked && (null != criteria.getWelfareIdentity())
						&& (condition.getWelfareIdentity().indexOf(criteria.getWelfareIdentity()) >= 0);
			}
			break;
		case REFERRAL:
			checked = criteria.isReferral();
			break;
		case PLACEMENT:
			checked = criteria.isGovermentPlacement();
			message = condition.getDescription();
			break;
		default:
			checked = true;
		}

		conditionVO.setChecked(checked);
		conditionVO.setCheckedMessage(message);

		return conditionVO;

	}

}
