package com.tist.service.impl;


import javax.annotation.Resource;
import javax.transaction.Transactional;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.tist.domain.Movie;
import com.tist.repository.MovieRepository;
import com.tist.service.CrudServiceImpl;
import com.tist.service.MovieService;

/**
 * 影音故事實作
 * @author Andy
 */
@Transactional
@Service("movieService")
public class MovieServiceImpl extends CrudServiceImpl<Movie, String>
	implements MovieService {

	MovieRepository repository;
	
	/**
     * 不複製的屬性
     */
    private static final String[] EXCLUDE_PROPERTIES = new String[] {
        "id",
        "createUserId",
        "createTime" };

    @Resource
    public void setRepository(MovieRepository repository) {
        super.setRepository(repository);
        this.repository = repository;
    }
    
	@Override
	public Movie fetchAndUpdateBy(Movie source) {
		if (null == source) {
            return null;
        }

		// 必須設定startDate
        source.setStartDate(java.time.LocalDate.now());
        if (StringUtils.isEmpty(source.getId())) {
            source.setId(null);
            return source;
        }

        Movie target = repository.findOne(source.getId());
        BeanUtils.copyProperties(source, target, EXCLUDE_PROPERTIES);
        return target;
	}

    @Override
    public Page<Movie> findByDisabledOrderBySortAsc(boolean disabled, Pageable pageable) {
        return repository.findByDisabledOrderBySortAsc(disabled, pageable);
    }

}
