package com.tist.repository;

import org.springframework.data.jpa.repository.EntityGraph;

import com.tist.domain.User;

public interface UserRepository extends BaseRepository<User, String> {

    @EntityGraph("with-department-roles")
    User findByUserId(String userId);
}
