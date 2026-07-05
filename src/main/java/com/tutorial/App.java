package com.tutorial;


import com.tutorial.inventory.InvalidPriceException;
import com.tutorial.inventory.Inventory;
import com.tutorial.inventory.Product;

import java.math.BigDecimal;

public class App
{
    public static void main( String[] args )
    {
        Product happyPathProduct = new Product("one", "one", new BigDecimal("10000"), 10);
        Product sadPathProduct = new Product("two", "two", new BigDecimal("-1000"), 1);
        Inventory inventory = new Inventory();

        try {
            inventory.addProduct(happyPathProduct);
        } catch (InvalidPriceException e) {
            System.out.println("e = " + e);
        }

        try {
            inventory.addProduct(sadPathProduct);
        } catch (InvalidPriceException e) {
            System.out.println("e = " + e);
        } finally {
            System.out.println("A Negative Price Product With Sku " + sadPathProduct.getSku()  + "Has Been Logged");
        }

        inventory.removeStock(happyPathProduct.getSku(), 8);
        try {
            inventory.removeStock(happyPathProduct.getSku(), 8);
        } catch (RuntimeException e) {
            System.out.println("out of stock = " + e);
        } finally {
            System.out.println("A Out Of Stock Product With Sku " + sadPathProduct.getSku()  + "Has Been Logged");
        }
    }
}
