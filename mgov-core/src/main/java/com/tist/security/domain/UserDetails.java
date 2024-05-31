package com.tist.security.domain;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.core.authority.SimpleGrantedAuthority;

import com.tist.domain.User;

/**
 * User Details
 * 
 * @author MJQ
 */
public class UserDetails extends org.springframework.security.core.userdetails.User {

    private static final long serialVersionUID = 6260992542369648223L;

    private User user;
    private List<String> roles;

    public UserDetails(User user, List<String> roles) {
        super(user.getName(), user.getPassword(),
            roles.stream().map(SimpleGrantedAuthority::new).collect(Collectors.toList()));
        this.user = user;
        this.roles = roles;
    }

    public User getUser() {
        return user;
    }

    public List<String> getRoles() {
        return roles;
    }

}