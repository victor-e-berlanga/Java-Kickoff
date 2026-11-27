package com.orderprocessing.service;

import com.orderprocessing.model.OrderResult;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;

public class OrderReport {
    public void write(Path output, List<OrderResult> results, List<String> errors) throws IOException {
        Instant timestamp = Instant.now();
        ZonedDateTime generatedAt = timestamp.atZone(ZoneId.systemDefault());
        LocalDate date = generatedAt.toLocalDate();
        LocalDateTime localTime = generatedAt.toLocalDateTime();

        List<String> lines = new ArrayList<>();
        lines.add("Reporte de pedidos del " + date);
        lines.add("Generado: " + localTime + " (" + generatedAt.getZone() + ")");
        lines.add("Pedidos procesados: " + results.size());
        lines.add("Pedidos rechazados: " + errors.size());
        lines.add("");

        BigDecimal total = new BigDecimal("0.00");
        for (OrderResult result : results) {
            lines.add(result.getOrder().getId() + " | " + result.getOrder().getCustomer()
                    + " | subtotal $" + result.getSubtotal()
                    + " | descuento $" + result.getDiscount()
                    + " | total $" + result.getTotal());
            total = total.add(result.getTotal());
        }
        lines.add("Total general: $" + total);
        lines.addAll(errors);
        Files.write(output, lines, StandardCharsets.UTF_8);
    }
}
