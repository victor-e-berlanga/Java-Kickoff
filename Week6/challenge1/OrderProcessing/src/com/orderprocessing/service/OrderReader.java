package com.orderprocessing.service;

import com.orderprocessing.model.Order;

import java.io.BufferedReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class OrderReader {
    public List<Order> read(Path input, List<String> errors) throws IOException {
        List<Order> orders = new ArrayList<>();
        Set<String> ids = new HashSet<>();

        try (BufferedReader reader = Files.newBufferedReader(input, StandardCharsets.UTF_8)) {
            if (!"id,customer,quantity,unit_price".equals(reader.readLine())) {
                throw new IOException("Encabezado esperado: id,customer,quantity,unit_price");
            }

            int lineNumber = 1;
            String line;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.trim().isEmpty()) {
                    continue;
                }
                try {
                    Order order = parseOrder(line);
                    if (!ids.add(order.getId())) {
                        throw new InvalidOrderException("ID duplicado: " + order.getId());
                    }
                    orders.add(order);
                } catch (InvalidOrderException exception) {
                    errors.add("Línea " + lineNumber + ": " + exception.getMessage());
                }
            }
        }
        return orders;
    }

    private Order parseOrder(String line) throws InvalidOrderException {
        String[] fields = line.split(",", -1);
        if (fields.length != 4) {
            throw new InvalidOrderException("Se esperaban 4 columnas");
        }

        String id = fields[0].trim();
        String customer = fields[1].trim();
        if (id.isEmpty() || customer.isEmpty()) {
            throw new InvalidOrderException("Falta el ID o el cliente");
        }

        int quantity;
        try {
            quantity = Integer.parseInt(fields[2].trim());
        } catch (NumberFormatException exception) {
            throw new InvalidOrderException("Cantidad inválida");
        }
        if (quantity <= 0) {
            throw new InvalidOrderException("La cantidad debe ser mayor a cero");
        }

        String priceField = fields[3].trim();
        if (!priceField.matches("[0-9]+([.][0-9]{1,2})?")) {
            throw new InvalidOrderException("Precio inválido");
        }
        BigDecimal price = new BigDecimal(priceField).setScale(2);
        if (price.signum() <= 0) {
            throw new InvalidOrderException("El precio debe ser mayor a cero");
        }
        return new Order(id, customer, quantity, price);
    }
}
