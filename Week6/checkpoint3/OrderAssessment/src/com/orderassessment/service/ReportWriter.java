package com.orderassessment.service;

import com.orderassessment.model.ProcessedOrder;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class ReportWriter {
    public void write(Path output, List<ProcessedOrder> orders, List<String> rejected) throws IOException {
        List<String> lines = new ArrayList<>();
        lines.add("Pedidos aceptados: " + orders.size());
        lines.add("Pedidos rechazados: " + rejected.size());
        lines.add("");

        Map<String, BigDecimal> totalsByCustomer = new TreeMap<>();
        for (ProcessedOrder order : orders) {
            lines.add(order.getOrder().getId() + " | " + order.getOrder().getCustomer()
                    + " | subtotal $" + order.getOrder().getSubtotal()
                    + " | descuento $" + order.getDiscount()
                    + " | total $" + order.getTotal());
            totalsByCustomer.merge(order.getOrder().getCustomer(), order.getTotal(), BigDecimal::add);
        }
        BigDecimal grandTotal = orders.stream()
                .map(ProcessedOrder::getTotal)
                .reduce(new BigDecimal("0.00"), BigDecimal::add);
        lines.add("Total general: $" + grandTotal);

        lines.add("");
        lines.add("Total por cliente:");
        totalsByCustomer.forEach((customer, total) -> lines.add(customer + ": $" + total));

        lines.add("");
        lines.addAll(rejected);
        Files.write(output, lines, StandardCharsets.UTF_8);
    }
}
