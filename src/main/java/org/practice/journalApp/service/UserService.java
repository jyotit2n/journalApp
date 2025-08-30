package org.practice.journalApp.service;

import org.practice.journalApp.entity.JournalEntity;
import org.practice.journalApp.entity.User;
import org.practice.journalApp.repository.UserRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

   /* @Autowired
    private JournalEntryService journalEntryService;*/

    private PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public User saveNewUser(User user){
        String encodedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(encodedPassword);
        user.setRoles(Arrays.asList("USER"));
        return userRepository.save(user);
    }
    public User saveNewAdmin(User user){
        String encodedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(encodedPassword);
        user.setRoles(Arrays.asList("USER", "ADMIN"));
        return userRepository.save(user);
    }

    public User saveUser(User user){
        return userRepository.save(user);
    }

    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    public Optional<User> getUserByID(ObjectId id){
        return userRepository.findById(id);
    }

    public User findByUserName(String userName){

        return userRepository.findByUserName(userName);
    }

    public void deletebyID(ObjectId myId) {
        userRepository.deleteById(myId);
    }

    public void deleteByName(String userName) {
        userRepository.deleteByUserName(userName);
    }
    public List<JournalEntity> findJournalByUserName(String userName){
        return userRepository.findByUserName(userName).getJournalEntries();
    }
}
