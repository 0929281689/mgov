package com.tist.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.tist.domain.Movie;

public interface MovieService extends CrudService<Movie, String> {
    
    Page<Movie> findByDisabledOrderBySortAsc(boolean disabled, Pageable pageable);   
}
