package com.orgsurat.model;

import java.time.LocalDate;

public class OutgoingLetter extends Letter {
    public OutgoingLetter() {}

    public OutgoingLetter(int id, String letterNumber, String subject, String sender, String receiver, LocalDate letterDate) {
        super(id, letterNumber, subject, sender, receiver, letterDate);
    }
}
