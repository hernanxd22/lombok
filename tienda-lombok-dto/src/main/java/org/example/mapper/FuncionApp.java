package org.example.mapper;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class FuncionApp {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static String getFechaString(LocalDate fecha) {
        if (fecha == null) return null;
        return fecha.format(FORMATTER);
    }
}
