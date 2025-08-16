package org.example;

public class BackstagePassItemUpdater implements SingleItemUpdater{

    static BackstagePassItemUpdater instance;

    private BackstagePassItemUpdater() {};

    @Override
    public void updateItem(ItemWrapper itemWrapper) {
        Item item = itemWrapper.getItem();
        item.setSaleDue(Math.max(-1, item.getSaleDue() - 1));

        if (item.getSaleDue() <= -1) {
            item.setQuality(0);
        }
        else if (item.getSaleDue() <= 5) {
            item.setQuality(Math.min(50, item.getQuality() + 3));
        }
        else if (item.getSaleDue() <= 10) {
            item.setQuality(Math.min(50, item.getQuality() + 2));
        }
        else {
            item.setQuality(Math.min(50, item.getQuality() + 1));
        }
    }

    public static BackstagePassItemUpdater getInstance() {
        if (instance == null) {
            instance = new BackstagePassItemUpdater();
        }
        return instance;
    }
}
