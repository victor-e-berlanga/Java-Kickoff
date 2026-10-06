package com.inventory.service;

import java.util.HashMap;
import com.inventory.model.Product;

public class Inventory {
    private HashMap<Product, Integer> products;

    public Inventory() {
        products = new HashMap<Product, Integer>();
    }

    private Product findProduct(int productId) {
        for(Product product : products.keySet()) {
            if(product.getId() == productId) {
                return product;
            }
        }

        return null;
    }

    public void addProduct(Product product) {
        if(!products.containsKey(product)) {
            products.put(product, 1);
        } else {
            IO.println("Product already in inventory");
            IO.println("If you want to add to the stock use addStock");
        }

    }

    public void addProduct(Product product, int quantity) {
        if(quantity < 0) {
            IO.println("Invalid number: Number can't less than 0");
            return;
        }
        
        if(!products.containsKey(product)) {
            products.put(product, quantity);
        } else {
            IO.println("Product already in inventory");
            IO.println("If you want to add to the stock use addStock");
        }
    }

    public void addStock(int productId, int quantity) {
        Product product = findProduct(productId);

        if(product == null) {
            IO.println("Product not found");
            return;
        }

        if(quantity <= 0) {
            IO.println("Invalid number: Quantity must be greater than 0");
            return;
        }

        int currentStock = products.get(product);

        products.put(product, currentStock + quantity);

    }

    public void removeStock(int productId, int quantity) {
        Product product = findProduct(productId);

        if(product == null) {
            IO.println("Product not found");
            return;
        }

        if(quantity <= 0) {
            IO.println("Invalid number: Quantity must be greater than 0");
            return;
        }

        
        int currentStock = products.get(product);
        
        if(currentStock < quantity) {
            IO.println("Not enough stock: Current stock " + currentStock);
            return;
        }

        products.put(product, currentStock - quantity);
    }

    public void removeProduct(int productId) {
        Product product = findProduct(productId);

        if(product == null) {
            IO.println("Product not found");
            return;
        }

        products.remove(product);
    }

    public Product searchProduct(int productId) {
        return findProduct(productId);
    }

    public void showLowStock(int limit) {
        if(limit < 0) {
            IO.println("Invalid number: Limit can't be less than 0");
            return;
        }

        boolean found = false;

        for(Product product : products.keySet()) {
            int stock = products.get(product);

            if(stock <= limit) {
                IO.println(product + " - Stock: " + stock);
                found = true;
            }
        }

        if(!found) {
            IO.println("No products with low stock");
        }
    }

    public void showInventory() {
        if(products.isEmpty()) {
            IO.println("Inventory is empty");
            return;
        }

        for(Product product : products.keySet()) {
            int stock = products.get(product);

            IO.println(product + " - Stock: " + stock);
        }
    }

}
