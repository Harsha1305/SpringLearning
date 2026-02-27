package com.engineerneedjob.journalapp.controller;

import com.engineerneedjob.journalapp.model.Journal;
import com.engineerneedjob.journalapp.service.JournalService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("api/journal")
public class JournalController {
    @Autowired
    private JournalService journalService;

    @GetMapping
    public ResponseEntity<List<Journal>> getListOfJournals()
    {
        List<Journal> listOfJournal = journalService.getListOfJournals();
        if (listOfJournal != null && !listOfJournal.isEmpty()) {
            return new ResponseEntity<>(listOfJournal, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping
    public ResponseEntity<Journal> addJournals(@RequestBody Journal journal)
    {
        journal.setDate(LocalDateTime.now());
        Journal entryJournal = journalService.addJournals(journal);
        if(entryJournal != null)
        {
            return new ResponseEntity<>(entryJournal, HttpStatus.CREATED);
        }
        else {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("id/{id}")
    public ResponseEntity<Journal> updateJournal(@PathVariable ObjectId id, @RequestBody Journal journal)
    {
        Journal entryJournal = journalService.updateJournal(id, journal);
        if(entryJournal != null)
        {
            return new ResponseEntity<>(entryJournal, HttpStatus.CREATED);
        }
        else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

    }

    @GetMapping("id/{id}")
    public ResponseEntity<Journal> getJournalById(@PathVariable ObjectId id)
    {
        Journal aOutJournal =  journalService.getJournalById(id);
        return aOutJournal != null ? new ResponseEntity<>(aOutJournal, HttpStatus.OK) :
                new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("userId/{userId}")
    public ResponseEntity<List<Journal>> getJournalByUserId(@PathVariable String userId)
    {
        List<Journal> aOutJournal =  journalService.getJournalByUserId(userId);
        return aOutJournal != null ? new ResponseEntity<>(aOutJournal, HttpStatus.OK) :
                new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("id/{id}")
    public ResponseEntity<?> deleteJournal(@PathVariable ObjectId id)
    {
        return journalService.deleteJournal(id) ? new ResponseEntity<>(HttpStatus.ACCEPTED) :
                new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

}
