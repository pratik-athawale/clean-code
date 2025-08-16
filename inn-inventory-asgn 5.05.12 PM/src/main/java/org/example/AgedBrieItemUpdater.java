package org.example;

public class AgedBrieItemUpdater implements SingleItemUpdater{

    static AgedBrieItemUpdater instance;
    private AgedBrieItemUpdater() {}
    @Override
    public void updateItem(ItemWrapper itemWrapper) {
        Item item = itemWrapper.getItem();
        item.setQuality(Math.min(50, item.getQuality() + 1));
        item.setSaleDue(Math.max(-1, item.getSaleDue() - 1));
    }

    public static AgedBrieItemUpdater getInstance() {
        if (instance == null) {
            instance = new AgedBrieItemUpdater();
        }
        return instance;
    }
}
