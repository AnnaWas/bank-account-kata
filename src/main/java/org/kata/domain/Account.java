package org.kata.domain;

import java.time.LocalDateTime;
import java.util.List;

public class Account {

    private final TransactionRepository transactionRepository;
    private final LocalDateTimeProvider localDateTimeProvider;

    public Account(TransactionRepository transactionRepository, LocalDateTimeProvider localDateTimeProvider) {
        this.transactionRepository = transactionRepository;
        this.localDateTimeProvider = localDateTimeProvider;
    }

    public void withdraw(int amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
        if (getBalance() - amount < 0) {
            throw new IllegalArgumentException("Insufficient funds");
        }
        transactionRepository.add(new Transaction(localDateTimeProvider.now(), -amount));
    }

    public void deposit(int amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
        transactionRepository.add(new Transaction(localDateTimeProvider.now(), amount));
    }

    public int getBalance() {
        return transactionRepository.getAllTransactions()
                .stream()
                .mapToInt(Transaction::getAmount)
                .sum();
    }

    public void print(StatementPrinter printer) {
        List<Transaction> transactions = transactionRepository.getAllTransactions();
        printer.print(transactions);
    }
}
