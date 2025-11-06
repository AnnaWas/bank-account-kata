package org.kata.application.query;

import org.kata.domain.StatementPrinter;

public class PrintStatementQuery {
    private final StatementPrinter printer;

    public PrintStatementQuery(StatementPrinter printer) {
        this.printer = printer;
    }

    public StatementPrinter getPrinter() {
        return printer;
    }
}
