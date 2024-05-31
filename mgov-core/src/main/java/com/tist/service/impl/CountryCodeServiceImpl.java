package com.tist.service.impl;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import javax.transaction.Transactional;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import com.tist.bean.Address;
import com.tist.domain.CountryCode;
import com.tist.domain.CountryType;
import com.tist.repository.CountryCodeRepository;
import com.tist.service.CountryCodeService;
import com.tist.service.CrudServiceImpl;

@Transactional
@Component("CountryCodeServiceImpl")
public class CountryCodeServiceImpl extends CrudServiceImpl<CountryCode, String>
    implements CountryCodeService {

    /**
     * 不複製的屬性
     */
    private static final String[] EXCLUDE_PROPERTIES = new String[] {
        "id",
        "parent",
        "type",
        "createUserId",
        "createTime" };

    @Resource
    private CountryCodeRepository repository;

    private Map<String, CountryCode> cityNameMap = null;
    private Map<String, CountryCode> cityCodeMap = null;

    /** 鄉鎮名稱可能重複，所以結構要多一層 */
    private Map<String, Map<String, CountryCode>> townNameMap = null;
    private Map<String, CountryCode> zipMap = null;

    private Pattern prefixWithZipCode = Pattern.compile("^\\d+");

    @PostConstruct
    public void init() {
        super.setRepository(repository);
    }

    @Override
    public CountryCode fetchAndUpdateBy(CountryCode source) {
        if (null == source) {
            return null;
        }

        if (StringUtils.isEmpty(source.getId())) {
            source.setId(null);
            // 設定type
            if (StringUtils.isEmpty(source.getParent().getId())) {
                source.setParent(null);
                source.setType(CountryType.縣市);
            } else {
                source.setParent(repository.getOne(source.getParent().getId()));
                if (source.getParent().getType() == CountryType.縣市) {
                    source.setType(CountryType.鄉鎮區);
                } else if (source.getParent().getType() == CountryType.鄉鎮區) {
                    source.setType(CountryType.村里);
                } else { // 其他的狀態不能新增資料
                    source.setType(null);
                }
            }
            return source;
        }

        CountryCode target = repository.findOne(source.getId());
        BeanUtils.copyProperties(source, target, EXCLUDE_PROPERTIES);

        return target;
    }

    @Override
    public List<CountryCode> findAll(String propertyName, Object value) {
        List<CountryCode> list = repository.findAll(propertyName, value);
        return list;
    }

    @Override
    public List<CountryCode> findByCode(String code) {
        return repository.findByCode(code);
    }

    @Override
    public List<CountryCode> findByIdNotAndCode(String id, String code) {
        return repository.findByIdNotAndCode(id, code);
    }

    @Override
    public List<CountryCode> findByParentCode(String code) {
        return repository.findDistinctByParentCode(code);
    }

    @Override
    public List<CountryCode> findByParentId(String parentId) {
        return repository.findByParentId(parentId);
    }

    @Override
    public List<CountryCode> findByParentIdOrderBySort(String parentId) {
        return repository.findByParentIdOrderBySort(parentId);
    }

    @Override
    public List<CountryCode> findByParentIdOrderBySortAsc(String parentId) {
        return repository.findByParentIdOrderBySortAsc(parentId);
    }

    @Override
    public List<CountryCode> findByType(CountryType type) {
        return repository.findByType(type);
    }

    @Override
    public List<CountryCode> findByTypeOrderBySortAsc(CountryType type) {
        return repository.findByTypeOrderBySortAsc(type);
    }

    @Override
    public Map<String, String> findMapByParentCode(String code) {
        return repository.findDistinctByParentCode(code).stream().collect(
            Collectors.toMap(CountryCode::getId, CountryCode::getName, (u, v) -> {
                throw new IllegalStateException(String.format("Duplicate key %s", u));
            }, LinkedHashMap::new));
    }

    @Override
    public Map<String, Map<String, String>> findNestedMapByParentCode(String code) {
        return repository.findDistinctByParentCode(code).stream().collect(
            Collectors.toMap(
                CountryCode::getId,
                c -> c.getChildren().stream().collect(
                    Collectors.toMap(CountryCode::getId, CountryCode::getName, (u, v) -> {
                        throw new IllegalStateException(
                            String.format("Duplicate key %s", u));
                    }, LinkedHashMap::new)),
                (u, v) -> {
                    throw new IllegalStateException(String.format("Duplicate key %s", u));
                },
                LinkedHashMap::new));
    }

    @Override
    public CountryCode findVillageByCode(String code) {
        return repository.findVillageByCode(code);
    }

    @Override
    public Address parseAddress(String input) {
        initCache();
        Address address = new Address();
        String road = input;
        if (StringUtils.isEmpty(road)) {
            return address;
        }

        road = road.replaceAll("台灣省", "");
        road = road.replaceAll("臺灣省", "");
        road = road.replaceAll("　", "");
        road = road.replaceAll(" ", "");

        // 將郵遞區號前面的中文字去掉
        road = road.replaceFirst("^(\\p{InCJKUnifiedIdeographs}{2,4})(\\d{3,5})", "$2");
        road = road.replaceAll("台", "臺");
        road = road.split(",|（|\\(|通訊|聯絡|連絡|、|；|;|:|：|\r\n")[0];

        Matcher matcher = prefixWithZipCode.matcher(road);
        if (matcher.find()) {
            String zipCode = StringUtils.substring(matcher.group(0), 0, 3);
            road = StringUtils.substring(road, matcher.group(0).length());
            if (zipMap.containsKey(zipCode)) {
                CountryCode town = zipMap.get(zipCode);
                address.setCityCode(town.getParent().getCode());
                address.setTownZip(zipCode);
                address.setTownCode(town.getCode());
                CountryCode city = cityCodeMap.get(town.getParent().getCode());
                road = road.replaceAll(
                    city.getName().substring(0, city.getName().length() - 1) + "(縣|市)",
                    "");
                while (startWithTownName(road, town.getName())) {
                    road = StringUtils.substring(road, town.getName().length());
                }
            }
        }

        String guessCityName = StringUtils.substring(road, 0, 3);
        if (cityNameMap.containsKey(guessCityName)) {
            address.setCityCode(cityNameMap.get(guessCityName).getCode());
            road = StringUtils.substring(road, 3);
            road = road.replaceAll(
                guessCityName.substring(0, guessCityName.length() - 1) + "(縣|市)",
                "");
        }

        // 鄉鎮的名稱長度是2~4的字
        for (int i = 2; i <= 4; i++) {
            String guessTownName = StringUtils.substring(road, 0, i);
            if (townNameMap.containsKey(guessTownName)) {
                Map<String, CountryCode> codes = townNameMap.get(guessTownName);
                if (codes.containsKey(address.getCityCode())) {
                    address.setTownCode(codes.get(address.getCityCode()).getCode());
                    address.setTownZip(codes.get(address.getCityCode()).getZip());
                } else {
                    Iterator<CountryCode> iterator = codes.values().iterator();
                    if (iterator.hasNext()) {
                        CountryCode code = iterator.next();
                        address.setCityCode(code.getParent().getCode());
                        address.setTownCode(code.getCode());
                        address.setTownZip(code.getZip());
                        CountryCode city = cityCodeMap.get(code.getParent().getCode());
                        road = road.replaceAll(
                            city.getName().substring(0, city.getName().length() - 1)
                                + "(縣|市)",
                            "");
                    }
                }
                while (startWithTownName(road, guessTownName)) {
                    road = StringUtils.substring(road, guessTownName.length());
                }
                break;
            }
        }
        address.setRoad(road);

        return address;
    }

    /**
     * 初始化，因為縣市鄉鎮異動機率較低，只進行一次初始設定即可，因為CountryCode關連不佳，所以規劃
     * cityNameMap與cityCodeMap讓鄉鎮關連或者尋找縣市代碼的時候可以快速搜尋，鄉鎮名稱由於不同縣市
     * 可能有相同的名稱，譬如『中區』，所以設計雙層結構
     */
    @Override
    public void initCache() {
        synchronized (this) {
            if (cityNameMap == null) {
                cityNameMap = new HashMap<String, CountryCode>();
                cityCodeMap = new HashMap<String, CountryCode>();
                townNameMap = new HashMap<String, Map<String, CountryCode>>();
                zipMap = new HashMap<String, CountryCode>();
                List<CountryCode> codes = findByType(CountryType.縣市);
                for (CountryCode code : codes) {
                    cityNameMap.put(code.getName(), code);
                    cityCodeMap.put(code.getCode(), code);
                    for (CountryCode town : code.getChildren()) {
                        if (!townNameMap.containsKey(town.getName())) {
                            townNameMap
                                .put(town.getName(), new HashMap<String, CountryCode>());
                        }
                        Map<String, CountryCode> codeMap = townNameMap
                            .get(town.getName());
                        codeMap.put(town.getParent().getCode(), town);
                        zipMap.put(town.getZip(), town);
                    }
                }
            }
        }
    }

    private boolean startWithTownName(String input, String townName) {
        if (StringUtils.startsWith(input, townName)) {
            return true;
        }

        String alias = StringUtils.substring(townName, 0, townName.length() - 1);
        if (StringUtils.startsWith(input, alias)) {
            return true;
        }
        return false;
    }

    @Override
    public void clearCache() {
        cityNameMap = null;
        cityCodeMap = null;
        townNameMap = null;
        zipMap = null;
    }

}
