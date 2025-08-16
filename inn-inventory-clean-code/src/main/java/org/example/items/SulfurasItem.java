package org.example.items;

public class SulfurasItem extends InnItem {

    public SulfurasItem(Item item) {
        super(item);
    }

    @Override
    public void updateItem() {
        this.setSaleDue(-1);
        this.setQuality(80);
    }
}
