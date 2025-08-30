package org.practice.journalApp.service;

import org.practice.journalApp.entity.User;
import org.practice.journalApp.repository.UserRepository;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class UserServicesTest {

    @Autowired
    private UserRepository userRepository;

    @Disabled
    @Test
    public void testFindUserName(){
        assertNotNull(userRepository.findByUserName("jpp"));
        User user = userRepository.findByUserName("jpp");
        assertFalse(user.getJournalEntries().isEmpty());
    }


    @ParameterizedTest
    @CsvSource({
            "1,1,2",
            "10,9,19"
    })
    public void test(int a, int b, int except){
        assertEquals(a+b, except);
    }


}
