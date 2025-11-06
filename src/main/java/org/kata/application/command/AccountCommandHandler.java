package org.kata.application.command;

import org.kata.domain.Account;
import org.kata.domain.LocalDateTimeProvider;
import org.kata.domain.TransactionRepository;

public class AccountCommandHandler {

    private final Account account;

    public AccountCommandHandler(TransactionRepository transactionRepository, LocalDateTimeProvider localDateTimeProvider) {
        this.account = new Account(transactionRepository, localDateTimeProvider);
    }

    public void handle(DepositCommand command) {
        account.deposit(command.getAmount());
    }

    public void handle(WithdrawCommand command) {
        account.withdraw(command.getAmount());
    }
}
