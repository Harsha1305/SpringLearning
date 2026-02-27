package com.engineerneedjob.journalapp.service;

import com.engineerneedjob.journalapp.dao.JournalEntityRepository;
import com.engineerneedjob.journalapp.model.Journal;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class JournalServiceImpl implements JournalService {
    @Autowired
    private JournalEntityRepository journalEntityRepository;

    @Override
    public List<Journal> getListOfJournals() {
        return journalEntityRepository.findAll();
    }

    @Override
    public Journal addJournals(Journal journal) {
        return journalEntityRepository.save(journal);
    }

    @Override
    public Journal updateJournal(ObjectId id, Journal journal) {
        Journal oldJournal = journalEntityRepository.findById(id).get();
        if(oldJournal != null){
            oldJournal.setJournalTitle(journal.getJournalTitle() != null && !journal.getJournalTitle().isEmpty() ?
                    journal.getJournalTitle() : oldJournal.getJournalTitle());
            oldJournal.setJournalName(journal.getJournalName() != null && !journal.getJournalName().isEmpty() ?
                    journal.getJournalName() : oldJournal.getJournalName());
            oldJournal.setJournalDescription(journal.getJournalDescription() != null &&
                    !journal.getJournalDescription().isEmpty() ?
                    journal.getJournalDescription() : oldJournal.getJournalDescription());
            oldJournal.setDate(LocalDateTime.now());
        }
        return journalEntityRepository.save(oldJournal);
    }

    @Override
    public Journal getJournalById(ObjectId id) {
        return journalEntityRepository.findById(id).isPresent() ?
                journalEntityRepository.findById(id).get() : null;
    }

    @Override
    public boolean deleteJournal(ObjectId id) {
        if(journalEntityRepository.existsById(id)) {
            journalEntityRepository.deleteById(id);
            return true;
        }
        return false;
    }

    @Override
    public List<Journal> getJournalByUserId(String userId) {
        return journalEntityRepository.findByUserId(userId);
    }
}
