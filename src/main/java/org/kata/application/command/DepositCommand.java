package org.kata.application.command;

public class DepositCommand {
    private int amount;

    public DepositCommand(int amount) {
        this.amount = amount;
    }

    public int getAmount() {
        return amount;
    }
}
