package org.practice.journalApp.service;

import org.practice.journalApp.entity.JournalEntity;
import org.practice.journalApp.entity.User;
import org.practice.journalApp.repository.JournalEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class JournalEntryService {

    @Autowired
    private JournalEntryRepository journalEntryRepository;

    @Autowired
    private UserService userService;
    @Transactional
    public JournalEntity saveToDB(JournalEntity journalEntity, String userName){
        try {
            User byUserName = userService.findByUserName(userName);
            journalEntity.setDate(LocalDateTime.now());
            JournalEntity savedJournal = journalEntryRepository.save(journalEntity);
            byUserName.getJournalEntries().add(savedJournal);
            userService.saveUser(byUserName);
            return savedJournal;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    public JournalEntity saveToDB(JournalEntity journalEntity){

        return journalEntryRepository.save(journalEntity);
    }

    public List<JournalEntity> getAllJournals(){
        return journalEntryRepository.findAll();
    }

    public Optional<JournalEntity> getJournalByID(ObjectId id){

        return journalEntryRepository.findById(id);
    }
    @Transactional
    public boolean deletebyID(ObjectId myId, String userName) {
        boolean isRemoved =false;
        try {
            User byUserName = userService.findByUserName(userName);
            isRemoved = byUserName.getJournalEntries().removeIf(x -> x.getId().equals(myId));
            userService.saveUser(byUserName);
            journalEntryRepository.deleteById(myId);
            return isRemoved;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
