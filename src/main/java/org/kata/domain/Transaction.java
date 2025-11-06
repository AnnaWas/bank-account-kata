package org.kata.domain;

import java.time.LocalDateTime;

public class Transaction {
    private LocalDateTime dateTime;
    private int amount;

    public Transaction(LocalDateTime dateTime, int amount) {
        this.dateTime = dateTime;
        this.amount = amount;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public int getAmount() {
        return amount;
    }
}
