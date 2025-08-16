package org.example;

@Deprecated
public class ItemUpdater implements ItemUpdaterAbstraction {

    @Override
    public void updateItem(ItemWrapper itemWrapper) {
        if (itemWrapper.getItemType() == ItemType.AGED_BRIE) {
            updateAgedBrie(itemWrapper);
        }
        else if (itemWrapper.getItemType() == ItemType.SULFURAS) {
            updateSulfuras(itemWrapper);
        }
        else if (itemWrapper.getItemType() == ItemType.BACKSTAGE_PASSES) {
            updateBackstagePass(itemWrapper);
        }
        else if (itemWrapper.getItemType() == ItemType.CONJURED) {
            updateConjured(itemWrapper);
        }
        else {
            updateNormalItem(itemWrapper);
        }
    }

    @Override
    public void updateAgedBrie(ItemWrapper itemWrapper) {
        Item item = itemWrapper.getItem();
        item.setQuality(Math.min(50, item.getQuality() + 1));
        item.setSaleDue(Math.max(-1, item.getSaleDue() - 1));
    }

    @Override
    public void updateSulfuras(ItemWrapper itemWrapper) {
        Item item = itemWrapper.getItem();
        item.setSaleDue(Math.max(-1, item.getSaleDue() - 1));
    }

    @Override
    public void updateBackstagePass(ItemWrapper itemWrapper) {
        Item item = itemWrapper.getItem();
        if (item.getSaleDue() <= 0) {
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

        item.setSaleDue(Math.max(-1, item.getSaleDue() - 1));
    }

    @Override
    public void updateConjured(ItemWrapper itemWrapper) {
        Item item = itemWrapper.getItem();
        item.setSaleDue(Math.max(-1, item.getSaleDue() - 1));
        item.setQuality(Math.max(0, item.getQuality() - 2));
    }

    @Override
    public void updateNormalItem(ItemWrapper itemWrapper) {
        Item item = itemWrapper.getItem();
        item.setSaleDue(Math.max(-1, item.getSaleDue() - 1));
        item.setQuality(Math.max(0, item.getQuality() - 1));
    }
}

