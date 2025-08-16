package org.example;

@Deprecated
public interface ItemUpdaterAbstraction {

    public void updateItem(ItemWrapper itemWrapper);

    public void updateAgedBrie(ItemWrapper itemWrapper);

    public void updateSulfuras(ItemWrapper itemWrapper);

    public void updateBackstagePass(ItemWrapper itemWrapper);

    public void updateConjured(ItemWrapper itemWrapper);

    public void updateNormalItem(ItemWrapper itemWrapper);
}

