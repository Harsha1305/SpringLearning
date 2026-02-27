package com.engineerneedjob.journalapp.service;

import com.engineerneedjob.journalapp.model.Journal;
import org.bson.types.ObjectId;

import java.util.List;


public interface JournalService {
    List<Journal> getListOfJournals();

    Journal addJournals(Journal journal);

    Journal updateJournal(ObjectId id, Journal journal);

    Journal getJournalById(ObjectId id);

    boolean deleteJournal(ObjectId id);

    List<Journal> getJournalByUserId(String userId);
}
