package kata.domain.service;

import org.junit.jupiter.api.Test;
import org.kata.application.command.AccountCommandHandler;
import org.kata.application.command.DepositCommand;
import org.kata.application.command.WithdrawCommand;
import org.kata.application.query.AccountQueryHandler;
import org.kata.application.query.PrintStatementQuery;
import org.kata.infrastructure.FixedDateTimeProvider;
import org.kata.infrastructure.InMemoryStatementPrinter;
import org.kata.infrastructure.InMemoryTransactionRepository;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AccountIntegrationTest {

    @Test
    void shouldCorrectlyHandleDepositsAndWithdrawalsAndPrintStatement() {
        // given
        InMemoryTransactionRepository repository = new InMemoryTransactionRepository();
        FixedDateTimeProvider dateTimeProvider = new FixedDateTimeProvider(LocalDateTime.of(2025,11,6,20,30));
        AccountCommandHandler commandHandler = new AccountCommandHandler(repository, dateTimeProvider);
        AccountQueryHandler queryHandler = new AccountQueryHandler(repository, dateTimeProvider);
        InMemoryStatementPrinter printer = new InMemoryStatementPrinter();

        // when
        commandHandler.handle(new DepositCommand(1000));
        commandHandler.handle(new WithdrawCommand(200));
        commandHandler.handle(new DepositCommand(500));

        // then
        queryHandler.handle(new PrintStatementQuery(printer));

        List<String> output = printer.getPrintedLines();

        assertTrue(output.stream().anyMatch(line -> line.contains("2025-11-06T20:30 1000 1000")), "Deposit of 1000 should be printed");
        assertTrue(output.stream().anyMatch(line -> line.contains("2025-11-06T20:30 -200 800")), "Withdrawal of 200 should be printed");
        assertTrue(output.stream().anyMatch(line -> line.contains("2025-11-06T20:30 500 1300")), "Deposit of 500 should be printed");
    }

    @Test
    void cannotWithdrawMoreThanBalance() {
        //given
        InMemoryTransactionRepository repository = new InMemoryTransactionRepository();
        FixedDateTimeProvider dateTimeProvider = new FixedDateTimeProvider(LocalDateTime.of(2025,11,6,20,30));
        AccountCommandHandler handler = new AccountCommandHandler(repository, dateTimeProvider);
        handler.handle(new DepositCommand(100));

        //when
        Exception exception = assertThrows(IllegalArgumentException.class, () ->
                handler.handle(new WithdrawCommand(200))
        );

        //then
        assertTrue(exception.getMessage().contains("Insufficient funds"));
    }

    @Test
    void cannotDepositOrWithdrawNegativeAmount() {
        InMemoryTransactionRepository repository = new InMemoryTransactionRepository();
        FixedDateTimeProvider dateTimeProvider = new FixedDateTimeProvider(LocalDateTime.of(2025, 11, 6, 20, 30));
        AccountCommandHandler handler = new AccountCommandHandler(repository, dateTimeProvider);

        // Deposit
        Exception depositEx = assertThrows(IllegalArgumentException.class,
                () -> handler.handle(new DepositCommand(-100))
        );
        assertTrue(depositEx.getMessage().contains("Amount must be positive"));

        // Withdraw
        Exception withdrawEx = assertThrows(IllegalArgumentException.class,
                () -> handler.handle(new WithdrawCommand(-50))
        );
        assertTrue(withdrawEx.getMessage().contains("Amount must be positive"));
    }

    @Test
    void emptyAccountShouldPrintNoTransactions() {
        InMemoryTransactionRepository repository = new InMemoryTransactionRepository();
        FixedDateTimeProvider dateTimeProvider = new FixedDateTimeProvider(LocalDateTime.of(2025, 11, 6, 20, 30));
        InMemoryStatementPrinter printer = new InMemoryStatementPrinter();

        new AccountQueryHandler(repository, dateTimeProvider).handle(new PrintStatementQuery(printer));
        List<String> output = printer.getPrintedLines();

        assertTrue(output.isEmpty(), "Empty account should print no transactions");
    }

}

