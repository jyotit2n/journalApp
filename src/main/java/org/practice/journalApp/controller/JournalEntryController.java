package org.practice.journalApp.controller;

import org.practice.journalApp.entity.JournalEntity;
import org.practice.journalApp.entity.User;
import org.practice.journalApp.service.JournalEntryService;
import org.practice.journalApp.service.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {

    @Autowired
    private JournalEntryService journalEntryService;

    @Autowired
    private UserService userService;

    @GetMapping
    public ResponseEntity<List<JournalEntity>> getAllJournalsByUser(){

        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String userName = authentication.getName();
            User user = userService.findByUserName(userName);
            List<JournalEntity> allJournals = user.getJournalEntries();
            return new ResponseEntity<>(allJournals, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

    }

    @PostMapping
    public ResponseEntity<JournalEntity> createJournal(@RequestBody JournalEntity journalEntity){

        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String userName = authentication.getName();
            JournalEntity journalEntity1 = journalEntryService.saveToDB(journalEntity, userName);
            return new ResponseEntity<>(journalEntity1, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("id/{myId}")
    public ResponseEntity<JournalEntity> getJournalByID(@PathVariable ObjectId myId){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();
        List<JournalEntity> journalByUserName = userService.findJournalByUserName(userName);
        List<JournalEntity> collect = journalByUserName.stream().filter(x -> x.getId().equals(myId)).collect(Collectors.toList());
        Optional<JournalEntity> journalByID = Optional.empty();
        if(!collect.isEmpty()){
            journalByID = journalEntryService.getJournalByID(myId);
          
        }
        return journalByID.map(journalEntity -> (new ResponseEntity<>(journalEntity,HttpStatus.OK)))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping("id/{myId}")
    public ResponseEntity<?> deleteJournalByID(@PathVariable ObjectId myId){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();
        boolean isDeleted = journalEntryService.deletebyID(myId, userName);
        if (isDeleted)
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        else
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PutMapping("id/{myId}")
    public ResponseEntity<JournalEntity> editJournalByID(
            @PathVariable ObjectId myId,
            @RequestBody JournalEntity newEntity){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();
        List<JournalEntity> journalByUserName = userService.findJournalByUserName(userName);
        List<JournalEntity> collect = journalByUserName.stream().filter(x -> x.getId().equals(myId)).collect(Collectors.toList());
        if(!collect.isEmpty()){
            JournalEntity oldEntry  = journalEntryService.getJournalByID(myId).orElse(null);
            if (oldEntry != null) {
                oldEntry.setTitle(newEntity.getTitle() != null && !newEntity.getTitle().equals("") ?
                        newEntity.getTitle() : oldEntry.getTitle());
                oldEntry.setContent(newEntity.getContent() != null && !newEntity.getContent().equals("") ?
                        newEntity.getContent() : oldEntry.getContent());
                JournalEntity updatedJournalEntity = journalEntryService.saveToDB(oldEntry);
                return new ResponseEntity<>(updatedJournalEntity, HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
