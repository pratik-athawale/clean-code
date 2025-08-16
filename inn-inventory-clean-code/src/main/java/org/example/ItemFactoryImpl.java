package org.example;

import org.example.items.*;

public class ItemFactoryImpl implements ItemFactory{
    @Override
    public InnItem getInnItem(Item item) {
        ItemType itemType = getItemType(item);
        switch (itemType) {
            case AGED_BRIE:
                return new AgedBrieItem(item);
            case SULFURAS:
                return new SulfurasItem(item);
            case BACKSTAGE_PASSES:
                return new BackstagePassItem(item);
            case CONJURED:
                return new ConjuredItem(item);
            default:
                return new NormalItem(item);
        }
    }

    private ItemType getItemType(Item item) {
        for (ItemType itemType: ItemType.values()) {
            if (item.getName().toUpperCase().contains(itemType.name())) {
                return itemType;
            }
        }
        return ItemType.NORMAL;
    }
}
