package com.gildedrose;

class GildedRose {
    String AGED_BRIE = "Aged Brie";
    String BACKSTAGE_PASSES = "Backstage passes to a TAFKAL80ETC concert";
    String SULFURAS = "Sulfuras, Hand of Ragnaros";
    String CONJURED = "Conjured Mana Cake";

    int MAX_QUALITY = 50;
    int MIN_QUALITY = 0;
    int QUALITY_STEP = 1;
    int QUALITY_CAKE_MULT = 2;
    int QUALITY_CAKE_DECREASE = 4;
    int SELL_IN_STEP = 1;
    int EXPIRATION_DAY = 0;
    int BACKSTAGE_FIRST_LIMIT = 11;
    int BACKSTAGE_SECOND_LIMIT = 6;

    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (int i = 0; i < items.length; i++) {
            if (isAgedBrie(items[i]) || isBackstagePass(items[i])) {
                if (items[i].quality < MAX_QUALITY) {
                    increaseQuality(items[i]);

                    if (isBackstagePass(items[i])) {
                        if (items[i].sellIn < BACKSTAGE_FIRST_LIMIT) {
                            if (items[i].quality < MAX_QUALITY) {
                                increaseQuality(items[i]);
                            }
                        }

                        if (items[i].sellIn < BACKSTAGE_SECOND_LIMIT) {
                            if (items[i].quality < MAX_QUALITY) {
                                increaseQuality(items[i]);
                            }
                        }
                    }
                }
            } else {
                if (items[i].quality > MIN_QUALITY) {
                    if (!isSulfuras(items[i])) {
                        decreaseQuality(items[i]);
                    }
                    if(isConjured(items[i])){
                        decreaseQualityByX(items[i], QUALITY_CAKE_MULT);
                    }

                }
            }

            if (!isSulfuras(items[i])) {
                decreaseSellIn(items[i]);
            }

            if (items[i].sellIn < EXPIRATION_DAY) {
                if (!isAgedBrie(items[i])) {
                    if (!isBackstagePass(items[i])) {
                        if (items[i].quality > MIN_QUALITY) {
                            if (!isSulfuras(items[i])) {
                                decreaseQuality(items[i]);
                            }
                            if (isConjured(items[i])) {
                                decreaseQualityByX(items[i], QUALITY_CAKE_DECREASE);
                            }

                        }
                    } else {
                        resetQuality(items[i]);
                    }
                } else {
                    if (items[i].quality < MAX_QUALITY) {
                        increaseQuality(items[i]);
                    }
                }
            }
        }
    }

    private boolean isAgedBrie(Item item) {
        return item.name.equals(AGED_BRIE);
    }

    private boolean isBackstagePass(Item item) {
        return item.name.equals(BACKSTAGE_PASSES);
    }

    private boolean isSulfuras(Item item) {
        return item.name.equals(SULFURAS);
    }

    private boolean isConjured(Item item) {
        return item.name.equals(CONJURED);
    }

    private void increaseQuality(Item item) {
        item.quality = item.quality + QUALITY_STEP;
    }

    private void decreaseQuality(Item item) {
        item.quality = item.quality - QUALITY_STEP;
    }

    private void decreaseQualityByX(Item item, int x) {
        item.quality = item.quality - QUALITY_STEP*x;
    }

    private void resetQuality(Item item) {
        item.quality = MIN_QUALITY;
    }

    private void decreaseSellIn(Item item) {
        item.sellIn = item.sellIn - SELL_IN_STEP;
    }
}
