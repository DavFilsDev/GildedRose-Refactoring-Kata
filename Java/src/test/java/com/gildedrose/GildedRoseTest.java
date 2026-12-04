package com.gildedrose;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

class GildedRoseTest {

    private static final String AGED_BRIE = "Aged Brie";
    private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    private static final String BACKSTAGE_PASS = "Backstage passes to a TAFKAL80ETC concert";
    private static final String CONJURED_ITEM = "Conjured Mana Cake";

    @Test
    void normal_item_loses_one_quality_point_and_one_sell_in_day() {
        Item item = new Item("+5 Dexterity Vest", 10, 20);

        update(item);

        assertAll(
                () -> assertEquals(9, item.sellIn),
                () -> assertEquals(19, item.quality));
    }

    @Test
    void normal_item_loses_two_quality_points_once_sell_in_date_has_passed() {
        Item item = new Item("+5 Dexterity Vest", 0, 20);

        update(item);

        assertAll(
                () -> assertEquals(-1, item.sellIn),
                () -> assertEquals(18, item.quality));
    }

    @Test
    void normal_item_quality_never_goes_below_zero() {
        Item item = new Item("+5 Dexterity Vest", 10, 0);

        update(item);

        assertEquals(0, item.quality);
    }

    @Test
    void normal_item_quality_never_goes_below_zero_after_sell_in_date() {
        Item item = new Item("+5 Dexterity Vest", 0, 1);

        update(item);

        assertEquals(0, item.quality);
    }

    @Test
    void aged_brie_gains_one_quality_point_per_day() {
        Item item = new Item(AGED_BRIE, 2, 0);

        update(item);

        assertEquals(1, item.quality);
    }

    @Test
    void aged_brie_gains_two_quality_points_per_day_after_sell_in_date() {
        Item item = new Item(AGED_BRIE, 0, 0);

        update(item);

        assertEquals(2, item.quality);
    }

    @Test
    void aged_brie_quality_never_exceeds_fifty() {
        Item item = new Item(AGED_BRIE, 10, 50);

        update(item);

        assertEquals(50, item.quality);
    }

    @Test
    void sulfuras_never_changes_sell_in_or_quality() {
        Item item = new Item(SULFURAS, 0, 80);

        update(item);

        assertAll(
                () -> assertEquals(0, item.sellIn),
                () -> assertEquals(80, item.quality));
    }

    @Test
    void backstage_pass_gains_one_quality_point_when_more_than_ten_days_remain() {
        Item item = new Item(BACKSTAGE_PASS, 15, 20);

        update(item);

        assertEquals(21, item.quality);
    }

    @Test
    void backstage_pass_gains_two_quality_points_when_ten_days_or_less_remain() {
        Item item = new Item(BACKSTAGE_PASS, 10, 20);

        update(item);

        assertEquals(22, item.quality);
    }

    @Test
    void backstage_pass_gains_three_quality_points_when_five_days_or_less_remain() {
        Item item = new Item(BACKSTAGE_PASS, 5, 20);

        update(item);

        assertEquals(23, item.quality);
    }

    @Test
    void backstage_pass_quality_never_exceeds_fifty() {
        Item item = new Item(BACKSTAGE_PASS, 5, 49);

        update(item);

        assertEquals(50, item.quality);
    }

    @Test
    void backstage_pass_quality_drops_to_zero_after_the_concert() {
        Item item = new Item(BACKSTAGE_PASS, 0, 20);

        update(item);

        assertEquals(0, item.quality);
    }

    @Test
    void conjured_item_loses_two_quality_points_per_day() {
        Item item = new Item(CONJURED_ITEM, 3, 6);

        update(item);

        assertAll(
                () -> assertEquals(2, item.sellIn),
                () -> assertEquals(4, item.quality));
    }

    @Test
    void conjured_item_loses_four_quality_points_after_sell_in_date() {
        Item item = new Item(CONJURED_ITEM, 0, 6);

        update(item);

        assertAll(
                () -> assertEquals(-1, item.sellIn),
                () -> assertEquals(2, item.quality));
    }

    @Test
    void conjured_item_quality_never_goes_below_zero() {
        Item item = new Item(CONJURED_ITEM, 10, 1);

        update(item);

        assertEquals(0, item.quality);
    }

    private static void update(Item item) {
        new GildedRose(new Item[] { item }).updateQuality();
    }
}
