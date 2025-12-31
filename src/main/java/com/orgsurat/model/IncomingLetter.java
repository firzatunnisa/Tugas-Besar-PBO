package com.orgsurat.model;

import java.time.LocalDate;

public class IncomingLetter extends Letter {
    public IncomingLetter() {}

    public IncomingLetter(int id, String letterNumber, String subject, String sender, String receiver, LocalDate letterDate) {
        super(id, letterNumber, subject, sender, receiver, letterDate);
    }
}
