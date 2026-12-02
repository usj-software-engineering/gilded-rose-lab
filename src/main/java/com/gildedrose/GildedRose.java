package com.gildedrose;

class GildedRose {
    Item[] items;

    private static final String AGED_BRIE = "Aged Brie";
    private static final String BACKSTAGE_PASS = "Backstage passes to a TAFKAL80ETC concert";
    private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    private static final String CONJURED_PREFIX = "Conjured ";
    private static final int MAX_QUALITY = 50;
    private static final int BACKSTAGE_PASS_DOUBLE_QUALITY_DAYS = 11;
    private static final int BACKSTAGE_PASS_TRIPLE_QUALITY_DAYS = 6;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (Item item : items) {
            if (isSulfuras(item)) {
                continue;
            }

            if (isAgedBrie(item)) {
                increaseQuality(item, 1);
                if (isOnOrPastSellByDate(item)) {
                    increaseQuality(item, 1);
                }
            } else if (isBackstagePass(item)) {
                if (isOnOrPastSellByDate(item)) {
                    item.quality = 0;
                } else {
                    increaseQuality(item, 1);
                    if (item.sellIn < BACKSTAGE_PASS_DOUBLE_QUALITY_DAYS) {
                        increaseQuality(item, 1);
                    }
                    if (item.sellIn < BACKSTAGE_PASS_TRIPLE_QUALITY_DAYS) {
                        increaseQuality(item, 1);
                    }
                }
            } else {
                int loss = isConjured(item) ? 2 : 1;
                decreaseQuality(item, loss);
                if (isOnOrPastSellByDate(item)) {
                    decreaseQuality(item, loss);
                }
            }

            item.sellIn--;
        }
    }

    private void increaseQuality(Item item, int amount) {
        item.quality = Math.min(MAX_QUALITY, item.quality + amount);
    }

    private void decreaseQuality(Item item, int amount) {
        item.quality = Math.max(0, item.quality - amount);
    }

    private static boolean isAgedBrie(Item item) {
        return item.name.equals(AGED_BRIE);
    }

    private static boolean isBackstagePass(Item item) {
        return item.name.equals(BACKSTAGE_PASS);
    }

    private static boolean isSulfuras(Item item) {
        return item.name.equals(SULFURAS);
    }

    private static boolean isConjured(Item item) {
        return item.name.startsWith(CONJURED_PREFIX);
    }

    private static boolean isOnOrPastSellByDate(Item item) {
        return item.sellIn <= 0;
    }
}
