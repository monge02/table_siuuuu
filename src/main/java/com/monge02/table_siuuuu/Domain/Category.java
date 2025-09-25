package com.monge02.table_siuuuu.Domain;

public class Category {

    private final int id;
    private final String name;
    private final Item item;

    public Category(int id, String name, Item item) {
        this.id = id;
        this.name = name;
        this.item = item;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Item getItem() {
        return item;
    }
}
