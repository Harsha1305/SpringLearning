package com.engineerneedjob.journalapp.dao;

import com.engineerneedjob.journalapp.model.Journal;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface JournalEntityRepository extends MongoRepository<Journal, ObjectId> {

    List<Journal> findByUserId(String userId);
}
