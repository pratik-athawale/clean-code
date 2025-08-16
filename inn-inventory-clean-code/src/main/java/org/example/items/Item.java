package org.example.items;

public class Item {
    private String name;
    private int saleDue;
    private int quality;

    public Item(String name, int saleDue, int quality) {
        this.name = name;
        this.saleDue = saleDue;
        this.quality = quality;
    }

    public String getName() {
        return this.name;
    }

    public int getSaleDue() {
        return this.saleDue;
    }

    public int getQuality() {
        return this.quality;
    }

}
