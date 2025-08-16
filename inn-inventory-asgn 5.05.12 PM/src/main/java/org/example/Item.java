package org.example;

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

    public void setName(String name) {
        this.name = name;
    }

    public void setSaleDue(int x) {
        this.saleDue = x;
    }

    public void setQuality(int x) {
        this.quality = x;
    }
}

