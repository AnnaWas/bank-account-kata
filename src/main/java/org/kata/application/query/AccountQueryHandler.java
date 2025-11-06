package org.kata.application.query;

import org.kata.domain.Account;
import org.kata.domain.LocalDateTimeProvider;
import org.kata.domain.TransactionRepository;

public class AccountQueryHandler {
    private final Account account;

    public AccountQueryHandler(TransactionRepository transactionRepository, LocalDateTimeProvider localDateTimeProvider) {
        this.account = new Account(transactionRepository, localDateTimeProvider);
    }

    public void handle(PrintStatementQuery query) {
        account.print(query.getPrinter());
    }
}
