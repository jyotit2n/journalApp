package org.practice.journalApp.service;

import org.practice.journalApp.entity.User;
import org.practice.journalApp.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

@Component
public class CustomUserDetailsServiceImpl implements UserDetailsService {

    private static final Logger logger = LoggerFactory.getLogger(CustomUserDetailsServiceImpl.class);

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUserName(username);
        if(user != null){
            logger.info("Validation started!!!");
            return org.springframework.security.core.userdetails.User.builder()
                    .username(user.getUserName()).password(user.getPassword())
                    .roles(user.getRoles().toArray(new String[0]))
                    .build();

        }
        logger.error("validation failed!!!");  
       throw new UsernameNotFoundException("user not found : " + username);
    }
}
