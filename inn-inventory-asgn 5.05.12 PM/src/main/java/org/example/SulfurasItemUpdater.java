package org.example;

public class SulfurasItemUpdater implements SingleItemUpdater{

    static SulfurasItemUpdater instance;

    private SulfurasItemUpdater() {}
    @Override
    public void updateItem(ItemWrapper itemWrapper) {
        Item item = itemWrapper.getItem();
        item.setSaleDue(-1);
        item.setQuality(80);
    }

    public static SulfurasItemUpdater getInstance() {
        if (instance == null) {
            instance = new SulfurasItemUpdater();
        }
        return instance;
    }
}
