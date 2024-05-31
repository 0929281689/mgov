package com.tist.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.tist.domain.Movie;

public interface MovieRepository extends BaseRepository<Movie, String> {
    
    Page<Movie> findByDisabledOrderBySortAsc(boolean disabled, Pageable pageable);
}
