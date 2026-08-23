package io.github.axlgutierrezl26.java17.record;

import java.time.LocalDate;

public record CustomerRecord(
        Long id,
        String name,
        LocalDate birthDay,
        boolean status
) {
}
