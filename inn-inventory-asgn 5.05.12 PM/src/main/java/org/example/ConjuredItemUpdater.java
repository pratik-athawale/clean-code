package org.example;

public class ConjuredItemUpdater implements SingleItemUpdater{

    static ConjuredItemUpdater instance;

    private ConjuredItemUpdater() {}

    @Override
    public void updateItem(ItemWrapper itemWrapper) {
        Item item = itemWrapper.getItem();
        item.setSaleDue(Math.max(-1, item.getSaleDue() - 1));
        item.setQuality(Math.max(0, item.getQuality() - 2));
    }

    public static ConjuredItemUpdater getInstance() {
        if (instance == null) {
            instance = new ConjuredItemUpdater();
        }
        return instance;
    }
}
