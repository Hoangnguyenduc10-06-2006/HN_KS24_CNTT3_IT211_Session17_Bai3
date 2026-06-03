package com.re.session17.service;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class TestUserDetailsService implements UserDetailsService {

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        if(username.equals("po")){
            return User.builder()
                    .username("po")
                    .password("{noop}123")
                    .roles("PO")
                    .build();
        }

        if(username.equals("sm")){
            return User.builder()
                    .username("sm")
                    .password("{noop}123")
                    .roles("SM")
                    .build();
        }

        if(username.equals("dev")){
            return User.builder()
                    .username("dev")
                    .password("{noop}123")
                    .roles("DEV")
                    .build();
        }

        if(username.equals("qa")){
            return User.builder()
                    .username("qa")
                    .password("{noop}123")
                    .roles("QA")
                    .build();
        }

        throw new UsernameNotFoundException("Không thấy tài khỏan");
    }
}