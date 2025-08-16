package org.example;

public interface ItemUpdaterFactory {

    SingleItemUpdater getItemUpdater(ItemWrapper itemWrapper);
}
