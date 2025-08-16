package org.example.items;

public abstract class InnItem {
    protected String name;
    protected int saleDue;
    protected int quality;

    public InnItem(Item item) {
        this.name = item.getName();
        this.saleDue = item.getSaleDue();
        this.quality = item.getQuality();
    }

    public abstract void updateItem();

    public int getSaleDue() {
        return saleDue;
    }

    public void setSaleDue(int saleDue) {
        this.saleDue = saleDue;
    }

    public int getQuality() {
        return quality;
    }

    public void setQuality(int quality) {
        this.quality = quality;
    }
}
