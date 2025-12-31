package com.orgsurat.model;

import java.time.LocalDate;

public class Letter {
    protected int id;
    protected String letterNumber;
    protected String subject;
    protected String sender;
    protected String receiver;
    protected LocalDate letterDate;

    public Letter() {}

    public Letter(int id, String letterNumber, String subject, String sender, String receiver, LocalDate letterDate) {
        this.id = id;
        this.letterNumber = letterNumber;
        this.subject = subject;
        this.sender = sender;
        this.receiver = receiver;
        this.letterDate = letterDate;
    }

    public int getId() { return id; }
    public String getLetterNumber() { return letterNumber; }
    public String getSubject() { return subject; }
    public String getSender() { return sender; }
    public String getReceiver() { return receiver; }
    public LocalDate getLetterDate() { return letterDate; }

    public void setId(int id) { this.id = id; }
    public void setLetterNumber(String letterNumber) { this.letterNumber = letterNumber; }
    public void setSubject(String subject) { this.subject = subject; }
    public void setSender(String sender) { this.sender = sender; }
    public void setReceiver(String receiver) { this.receiver = receiver; }
    public void setLetterDate(LocalDate letterDate) { this.letterDate = letterDate; }
}
