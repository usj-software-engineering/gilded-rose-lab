package com.gildedrose;

class GildedRose {
    Item[] items;

    public static final String BackStage = "Backstage passes to a TAFKAL80ETC concert";
    public static final String Sulfuras = "Sulfuras, Hand of Ragnaros";
    public static final String Brie = "Aged Brie";
    public static final String Conjured = "Conjured Mana Cake";
    public static final int MaxQuality = 50;
    public static final int MinQuality = 0;
    public static final int MinSellIn = 0;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    private boolean QualityGreaterThanMinQuality(Item items){
        return items.quality > 0;
    }

    private boolean QualityLessThanMaxQuality(Item items){
        return items.quality < 50;
    }

    private boolean QualityLessThanEleven(Item items){
        return items.quality < 11;
    }

    private boolean QualityLessThanMinQuality(Item items){
        return items.quality < 0;
    }

    private boolean QualityLessThanSix(Item items){
        return items.quality < 6;
    }

    private int AddOneQuality(Item items){
        return items.quality + 1;
    }

    private int SubtractOneQuality(Item items){
        return items.quality - 1;
    }

    private int SubtractOneSellin(Item items){
        return items.sellIn - 1;
    }

    private boolean isBrie(Item items){
        return items.name.equals(Brie);
    }


    private boolean isBackStage(Item items){
        return items.name.equals(BackStage);
    }

    private boolean isSulfuras(Item items){
        return items.name.equals(Sulfuras);
    }

    private boolean isConjured(Item items){
        return items.name.equals(Conjured);
    }

    public void updateQuality() {
        for (int i = 0; i < items.length; i++) {
            Item item = items[i];
            if (!isBrie(item) && !isBackStage(item)) {
                if (QualityGreaterThanMinQuality(item)) {
                    if (!isSulfuras(item)) {
                        item.quality = SubtractOneQuality(item);
                        if (isConjured(item)){
                            item.quality = SubtractOneQuality(item);
                            if(item.sellIn == MinSellIn){
                                item.quality = SubtractOneQuality(item);
                                item.quality = SubtractOneQuality(item);
                            }
                            if(item.quality > MinQuality){
                                item.quality = MinQuality;
                            }
                        }
                    }
                    
                }

            
            } else {
                if (QualityLessThanMaxQuality(item)) {
                    item.quality = AddOneQuality(item);

                    if (isBackStage(item)) {
                        if (QualityLessThanEleven(item)) {
                            if (QualityLessThanMaxQuality(item)) {
                                item.quality = AddOneQuality(item);
                            }
                        }

                        if (QualityLessThanSix(item)) {
                            if (QualityLessThanMaxQuality(item)) {
                                item.quality = AddOneQuality(item);
                            }
                        }
                    }
                }
            }

            if (!isSulfuras(item)) {

                item.sellIn = SubtractOneSellin(item);
            }

            if (QualityLessThanMinQuality(item)) {
                if (!isBrie(item)) {
                    if (!isBackStage(item)) {
                        if (QualityGreaterThanMinQuality(item)) {
                            if (!isSulfuras(item)) {
                                item.quality = SubtractOneQuality(item);
                            }
                        }
                    } else {
                        item.quality = item.quality - item.quality;
                    }
                } else {
                    if (QualityLessThanMaxQuality(item)) {
                        item.quality = AddOneQuality(item);
                    }
                }
            }
        }
    }
}
