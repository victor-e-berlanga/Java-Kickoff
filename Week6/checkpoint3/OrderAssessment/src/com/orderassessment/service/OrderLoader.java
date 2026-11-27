package com.orderassessment.service;

import com.orderassessment.model.Order;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class OrderLoader {
    public List<Order> load(Path input, List<String> rejected) throws IOException {
        List<String> lines = Files.readAllLines(input, StandardCharsets.UTF_8);
        if (lines.isEmpty() || !"id,customer,category,quantity,unit_price".equals(lines.get(0))) {
            throw new IOException("Encabezado esperado: id,customer,category,quantity,unit_price");
        }

        List<Order> orders = new ArrayList<>();
        Set<String> ids = new HashSet<>();
        for (int index = 1; index < lines.size(); index++) {
            String line = lines.get(index).trim();
            if (line.isEmpty()) {
                continue;
            }
            try {
                Order order = parse(line);
                if (!ids.add(order.getId())) {
                    throw new IllegalArgumentException("ID duplicado: " + order.getId());
                }
                orders.add(order);
            } catch (IllegalArgumentException exception) {
                rejected.add("Línea " + (index + 1) + ": " + exception.getMessage());
            }
        }
        return orders;
    }

    private Order parse(String line) {
        String[] fields = line.split(",", -1);
        if (fields.length != 5) {
            throw new IllegalArgumentException("Se esperaban 5 columnas");
        }

        String id = fields[0].trim();
        String customer = fields[1].trim();
        if (id.isEmpty() || customer.isEmpty()) {
            throw new IllegalArgumentException("Falta el ID o el cliente");
        }

        Order.Category category;
        try {
            category = Order.Category.valueOf(fields[2].trim());
        } catch (IllegalArgumentException exception) {
            throw new IllegalArgumentException("Categoría inválida. Usa REGULAR o MEMBER");
        }

        int quantity;
        try {
            quantity = Integer.parseInt(fields[3].trim());
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("Cantidad inválida");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a cero");
        }

        String priceField = fields[4].trim();
        if (!priceField.matches("[0-9]+([.][0-9]{1,2})?")) {
            throw new IllegalArgumentException("Precio inválido");
        }
        BigDecimal unitPrice = new BigDecimal(priceField).setScale(2);
        if (unitPrice.signum() <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor a cero");
        }

        return new Order(id, customer, category, quantity, unitPrice);
    }
}
