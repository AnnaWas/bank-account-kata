package org.kata.application.command;

public class WithdrawCommand {
    private int amount;

    public WithdrawCommand(int amount) {
        this.amount = amount;
    }

    public int getAmount() {
        return amount;
    }
}
