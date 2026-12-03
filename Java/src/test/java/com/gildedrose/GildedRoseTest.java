package com.gildedrose;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class GildedRoseTest {

    @Test
    void updatesInventoryTest() {
        Item[] items = {
            new Item("+5 Dexterity Vest", 2, 10),
            new Item("Aged Brie", 0, 49),
            new Item("Backstage passes to a TAFKAL80ETC concert", 5, 48),
            new Item("Sulfuras, Hand of Ragnaros", 0, 80),
            new Item("Conjured Mana Cake", 0, 3)
        };

        GildedRose app = new GildedRose(items);
        app.updateQuality();

        assertItem(items[0], "+5 Dexterity Vest", 1, 9);
        assertItem(items[1], "Aged Brie", -1, 50);
        assertItem(items[2], "Backstage passes to a TAFKAL80ETC concert", 4, 50);
        assertItem(items[3], "Sulfuras, Hand of Ragnaros", 0, 80);
        assertItem(items[4], "Conjured Mana Cake", -1, 0);
    }

    private void assertItem(Item item, String name, int sellIn, int quality) {
        assertAll(
            () -> assertEquals(name, item.name, "name"),
            () -> assertEquals(sellIn, item.sellIn, "sellIn"),
            () -> assertEquals(quality, item.quality, "quality")
        );
    }
}
