package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GildedRose {
    private List<ItemWrapper> itemsList;
    private ItemUpdaterFactory itemUpdaterFactory;

    GildedRose(Item[] items, ItemUpdaterFactory itemUpdaterFactory) {
        itemsList = new ArrayList<>();
        this.itemUpdaterFactory = itemUpdaterFactory;
        for (Item item: items) {
            ItemType itemType = findItemType(item);
            ItemWrapper itemWrapper = new ItemWrapper(item, itemType);
            itemsList.add(itemWrapper);
        }
    }

    public ItemType findItemType(Item item) {
        for (ItemType itemType: ItemType.values()) {
            if (item.getName().toUpperCase().contains(itemType.name())) {
                return itemType;
            }
        }
        return ItemType.NORMAL;
    }

    public void updateQuality() {
        for (ItemWrapper itemWrapper: itemsList) {
            itemUpdaterFactory.getItemUpdater(itemWrapper).updateItem(itemWrapper);
        }
    }

    public List<ItemWrapper> getItems() {
        return this.itemsList;
    }

    public ItemUpdaterFactory getItemUpdaterFactory() {
        return itemUpdaterFactory;
    }

    public void setItemUpdaterFactory(ItemUpdaterFactory itemUpdaterFactory) {
        this.itemUpdaterFactory = itemUpdaterFactory;
    }
}

