package com.gildedrose;

import static com.gildedrose.GildedRoseTest.afterOneDay;
import static com.gildedrose.GildedRoseTest.assertItem;

//import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

//@Disabled("Delete this line when you start adding Conjured items")
class ConjuredItemTest {

    private static final String CONJURED_ITEM = "Conjured Mana Cake";

    @Test
    void losesTwoQualityPointsBeforeTheSellByDate() {
        Item item = afterOneDay(CONJURED_ITEM, 3, 6);

        assertItem(item, 2, 4);
    }

    @Test
    void losesTwoQualityPointsOnTheLastDayToSell() {
        Item item = afterOneDay(CONJURED_ITEM, 1, 6);

        assertItem(item, 0, 4);
    }

    @Test
    void losesFourQualityPointsOnceTheSellByDateHasPassed() {
        Item item = afterOneDay(CONJURED_ITEM, 0, 10);

        assertItem(item, -1, 6);
    }

    @Test
    void neverHasNegativeQuality() {
        Item item = afterOneDay(CONJURED_ITEM, 3, 1);

        assertItem(item, 2, 0);
    }

    @Test
    void neverHasNegativeQualityAfterTheSellByDate() {
        Item item = afterOneDay(CONJURED_ITEM, 0, 3);

        assertItem(item, -1, 0);
    }
}
