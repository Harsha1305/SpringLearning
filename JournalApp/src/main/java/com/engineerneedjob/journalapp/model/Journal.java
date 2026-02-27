package com.engineerneedjob.journalapp.model;

import com.mongodb.lang.NonNull;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "journals")
public class Journal {

    @Id
    private ObjectId id;
    private String userId;
    private String journalName;
    private String journalDescription;
    private String journalTitle;
    private LocalDateTime date;

    public Journal() {}

    public Journal(@NonNull String userId, String journalName,
                   String journalDescription, String journalTitle, LocalDateTime date) {
        this.userId = userId;
        this.journalName = journalName;
        this.journalDescription = journalDescription;
        this.journalTitle = journalTitle;
        this.date = date;
    }

    public ObjectId getId() {
        return id;
    }

    public void setId(ObjectId id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getJournalName() {
        return journalName;
    }

    public void setJournalName(String journalName) {
        this.journalName = journalName;
    }

    public String getJournalDescription() {
        return journalDescription;
    }

    public void setJournalDescription(String journalDescription) {
        this.journalDescription = journalDescription;
    }

    public String getJournalTitle() {
        return journalTitle;
    }

    public void setJournalTitle(String journalTitle) {
        this.journalTitle = journalTitle;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }
}
