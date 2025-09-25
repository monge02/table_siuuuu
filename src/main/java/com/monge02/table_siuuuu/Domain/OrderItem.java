package com.monge02.table_siuuuu.Domain;

public class OrderItem {

    private final int quantity;
    private final Item item;
    private final Category category;

    public OrderItem(int quantity, Item item, Category category) {
        this.quantity = quantity;
        this.item = item;
        this.category = category;
    }

    public Item getItem() {
        return item;
    }

    public int getQuantity() {
        return quantity;
    }

    public Category getCategory() {
        return category;
    }

    public int getItemTotal() {
        return item.getPrice() * getQuantity();
    }
}
