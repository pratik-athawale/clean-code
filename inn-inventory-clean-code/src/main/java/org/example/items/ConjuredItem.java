package org.example.items;

public class ConjuredItem extends InnItem {

    public ConjuredItem(Item item) {
        super(item);
    }

    @Override
    public void updateItem() {
        this.setSaleDue(Math.max(-1, this.getSaleDue() - 1));
        this.setQuality(Math.max(0, this.getQuality() - 2));
    }
}
