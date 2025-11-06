package org.kata.infrastructure;

import org.kata.domain.StatementPrinter;
import org.kata.domain.Transaction;

import java.util.ArrayList;
import java.util.List;

public class InMemoryStatementPrinter implements StatementPrinter {

    private final List<String> printedLines = new ArrayList<>();

    @Override
    public void print(List<Transaction> transactions) {
        printedLines.clear();

        int runningBalance = 0;
        for (Transaction t: transactions) {
            runningBalance += t.getAmount();
            printedLines.add(t.getDateTime() + " " + t.getAmount() + " " + runningBalance);
        }
    }

    public List<String> getPrintedLines() {
        return printedLines;
    }
}

