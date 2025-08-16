package org.example.items;

public class BackstagePassItem extends InnItem {
    public BackstagePassItem(Item item) {
        super(item);
    }

    @Override
    public void updateItem() {
        this.setSaleDue(Math.max(-1, this.getSaleDue() - 1));

        if (this.getSaleDue() <= -1) {
            this.setQuality(0);
        }
        else if (this.getSaleDue() <= 5) {
            this.setQuality(Math.min(50, this.getQuality() + 3));
        }
        else if (this.getSaleDue() <= 10) {
            this.setQuality(Math.min(50, this.getQuality() + 2));
        }
        else {
            this.setQuality(Math.min(50, this.getQuality() + 1));
        }
    }

}
