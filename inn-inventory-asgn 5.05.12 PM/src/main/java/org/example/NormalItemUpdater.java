package org.example;

public class NormalItemUpdater implements SingleItemUpdater{

    static NormalItemUpdater instance;

    private NormalItemUpdater() {}

    @Override
    public void updateItem(ItemWrapper itemWrapper) {
        Item item = itemWrapper.getItem();
        item.setSaleDue(Math.max(-1, item.getSaleDue() - 1));
        item.setQuality(Math.max(0, item.getQuality() - 1));
    }

    public static NormalItemUpdater getInstance() {
        if (instance == null) {
            instance = new NormalItemUpdater();
        }
        return instance;
    }
}
