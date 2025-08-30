// CustomUserDetailsServiceImplTest.java
package org.practice.journalApp.service;

import org.practice.journalApp.entity.User;
import org.practice.journalApp.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CustomUserDetailsServiceImplTest {

    @InjectMocks
    private CustomUserDetailsServiceImpl userDetailsService;

    @Mock
    private UserRepository userRepository;

    @Test
    void loadUserByUsernameTest() {
        User mockUser = new User();
        mockUser.setUserName("jpp");
        mockUser.setPassword("inrinrick");
        mockUser.setRoles(new ArrayList<>());

        when(userRepository.findByUserName(anyString())).thenReturn(mockUser);

        UserDetails user = userDetailsService.loadUserByUsername("jpp");
        assertNotNull(user);
    }
}