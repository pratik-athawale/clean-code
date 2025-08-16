package org.example.items;

public class AgedBrieItem extends InnItem {

    public AgedBrieItem(Item item) {
        super(item);
    }

    @Override
    public void updateItem() {
        this.setSaleDue(Math.max(-1, this.getSaleDue() - 1));
        this.setQuality(Math.min(50, this.getQuality() + 1));
    }
}
