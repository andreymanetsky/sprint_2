package service;

import model.Food;

public class ShoppingCart {
    private Food[] items;

    public ShoppingCart(Food[] items) {
        this.items = new Food[items.length];
        for (int i = 0; i < items.length; i++) {
            this.items[i] = items[i];
        }
    }

    public double getTotalPriceWithoutDiscount() {
        double total = 0.0;
        for (int i = 0; i < items.length; i++) {
            total += items[i].getPrice() * items[i].getAmount() ;
        }
        return total;
    }

    public double getTotalPriceWithDiscount() {
        double totalDiscount = 0.0;
        for (int i = 0; i < items.length; i++) {
            totalDiscount += items[i].getPrice() * items[i].getDiscount() * items[i].getAmount()/ 100;
        }
        return getTotalPriceWithoutDiscount() - totalDiscount;
    }

    public double getTotalPriceVegetarianWithoutDiscount() {
        double total = 0.0;
        for (int i = 0; i < items.length; i++) {
            if (items[i].isVegetarian()) {
                total += items[i].getPrice() * items[i].getAmount();
            }
        }
        return total;
    }
}