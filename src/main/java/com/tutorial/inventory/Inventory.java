package com.tutorial.inventory;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Inventory {
    private List<Product> productList = new ArrayList<Product>();

    public void addProduct(Product product) throws InvalidPriceException {
        if (product.getPrice().compareTo(BigDecimal.ZERO) < 0) {
            throw new InvalidPriceException("The Product With Sku : " + product.getSku() + " Have Negative Price");

        }
        productList.add(product);
    }

    public void removeStock(String sku, int quantity) {
        Product product = findProductBySku(sku);
        if (product.getQuantity() - quantity < 0) {
            throw new InsufficientStockException("The Product With Sku " + product.getSku() + " Has Been Out Of Stock");
        }
        product.setQuantity(product.getQuantity() - quantity);
    }

    public void restock(String sku, int quantity) {
        Product product = findProductBySku(sku);
        product.setQuantity(product.getQuantity() + quantity);
    }

    private Product findProductBySku(String sku) {
        return this.productList.stream().filter(prd -> prd.getSku().equals(sku)).findFirst().orElseThrow(
                () -> new ProductNotFoundException("Product With Sku" + sku + "Not Found")
        );
    }
}
