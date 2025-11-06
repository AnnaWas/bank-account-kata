package org.kata.infrastructure;

import org.kata.domain.LocalDateTimeProvider;

import java.time.LocalDateTime;

public class FixedDateTimeProvider implements LocalDateTimeProvider {
    private final LocalDateTime fixedDateTime;

    public FixedDateTimeProvider(LocalDateTime fixedDateTime) {
        this.fixedDateTime = fixedDateTime;
    }

    @Override
    public LocalDateTime now() {
        return fixedDateTime;
    }
}
