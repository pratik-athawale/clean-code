package org.example;

import java.util.List;

public class ItemUpdaterFactoryImpl implements ItemUpdaterFactory{

    @Override
    public SingleItemUpdater getItemUpdater(ItemWrapper itemWrapper) {
        ItemType itemType = itemWrapper.getItemType();
        switch (itemType) {
            case AGED_BRIE:
                return AgedBrieItemUpdater.getInstance();
            case SULFURAS:
                return SulfurasItemUpdater.getInstance();
            case BACKSTAGE_PASSES:
                return BackstagePassItemUpdater.getInstance();
            case CONJURED:
                return ConjuredItemUpdater.getInstance();
            default:
                return NormalItemUpdater.getInstance();
        }
    }
}
