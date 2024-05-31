package com.tist.security.service.impl;

import java.util.stream.Collectors;

import javax.inject.Inject;
import javax.servlet.http.HttpServletRequest;
import javax.transaction.Transactional;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import com.tist.domain.User;
import com.tist.repository.UserRepository;

/**
 * User Details Service Implement
 * 
 * @author MJQ
 */
@Transactional
@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Inject
    private UserRepository userRepository;

    @Inject
    private LoginAttemptService loginAttemptService;

    @Override
    public UserDetails loadUserByUsername(String username)
        throws UsernameNotFoundException {
        String ip = getClientIp();
        if (loginAttemptService.isBlocked(ip)) {
            throw new RuntimeException("blocked");
        }

        User user = userRepository.findOne("userId", username);
        if (user == null) {
            throw new UsernameNotFoundException("Username not found.");
        } else {
            return new com.tist.security.domain.UserDetails(user,
                user.getRoles().stream().map(role -> role.getNo()).collect(
                    Collectors.toList()));
        }
    }

    private String getClientIp() {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder
            .currentRequestAttributes()).getRequest();
        String xfHeader = request.getHeader("X-Forwarded-For");
        if (xfHeader == null) {
            return request.getRemoteAddr();
        }
        return xfHeader.split(",")[0];
    }
}