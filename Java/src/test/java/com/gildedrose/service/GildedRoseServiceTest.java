package com.gildedrose.service;

import com.gildedrose.Item;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class GildedRoseServiceTest {

    @ParameterizedTest(name = "{0}: sellIn {1} -> {2}")
    @CsvSource({
        "+5 Dexterity Vest, 10, 9",
        "Aged Brie, 2, 1",
        "Elixir of the Mongoose, 5, 4",
        "'Sulfuras, Hand of Ragnaros', 0, 0",
        "'Sulfuras, Hand of Ragnaros', -1, -1",
        "Backstage passes to a TAFKAL80ETC concert, 15, 14",
        "Backstage passes to a TAFKAL80ETC concert, 10, 9",
        "Backstage passes to a TAFKAL80ETC concert, 5, 4",
        "Conjured Mana Cake, 3, 2"
    })
    void calculatesSellInWithoutMutatingItemTest(String name, int sellIn, int expected) {
        Item item = new Item(name, sellIn, 20);
        assertEquals(expected, GildedRoseService.calculateNewSellIn(item));
        assertEquals(sellIn, item.sellIn);
        assertEquals(20, item.quality);
        assertEquals(name, item.name);
    }

    // The second argument is the sellIn AFTER the daily decrement.
    @ParameterizedTest(name = "standard: newSellIn={0}, quality {1} -> {2}")
    @CsvSource({"9,20,19", "0,20,19", "-1,20,18", "-2,18,16",
                "9,1,0", "9,0,0", "-1,0,0", "-1,1,0", "-1,2,0", "9,50,49"})
    void calculatesStandardQualityTest(int newSellIn, int quality, int expected) {

        assertQuality("Elixir of the Mongoose", newSellIn, quality, expected);
    }

    @ParameterizedTest(name = "brie: newSellIn={0}, quality {1} -> {2}")
    @CsvSource({"9,20,21", "0,20,21", "-1,20,22", "-2,20,22",
                "9,0,1", "-1,0,2", "9,49,50", "9,50,50", "-1,48,50", "-1,49,50", "-1,50,50"})
    void calculatesAgedBrieQualityTest(int newSellIn, int quality, int expected) {

        assertQuality("Aged Brie", newSellIn, quality, expected);
    }

    @ParameterizedTest(name = "backstage: newSellIn={0}, quality {1} -> {2}")
    @CsvSource({"10,20,21", "9,20,22", "5,20,22", "4,20,23", "0,20,23",
                "-1,20,0", "-2,20,0", "-1,50,0", "10,49,50", "9,49,50",
                "4,48,50", "4,49,50", "4,50,50", "0,0,3"})
    void calculatesBackstageQualityTest(int newSellIn, int quality, int expected) {

        assertQuality("Backstage passes to a TAFKAL80ETC concert", newSellIn, quality, expected);
    }

    @ParameterizedTest
    @CsvSource({"10", "0", "-1"})
    void preservesLegendaryQualityTest(int sellIn) {
        Item item = new Item("Sulfuras, Hand of Ragnaros", sellIn, 80);
        assertEquals(80, GildedRoseService.calculateNewQuality(item, sellIn));
        assertEquals(80, item.quality);
        assertEquals(sellIn, item.sellIn);
    }

    @ParameterizedTest(name = "conjured: newSellIn={0}, quality {1} -> {2}")
    @CsvSource({"9,20,18", "0,20,18", "-1,20,16", "-2,20,16",
                "9,0,0", "9,1,0", "9,2,0", "-1,0,0", "-1,1,0", "-1,2,0", "-1,3,0", "-1,4,0", "9,50,48"})
    void calculatesConjuredQualityTest(int newSellIn, int quality, int expected) {

        assertQuality("Conjured Mana Cake", newSellIn, quality, expected);
    }

    @ParameterizedTest
    @CsvSource({
        "'Sulfuras, Hand of Ragnaros', true, false, false, false",
        "Aged Brie, false, true, false, false",
        "Backstage passes to a TAFKAL80ETC concert, false, false, true, false",
        "Conjured Mana Cake, false, false, false, true",
        "Elixir of the Mongoose, false, false, false, false"
    })
    void identifiesProductTypesTest(String name, boolean legendary, boolean brie,
                               boolean backstage, boolean conjured) {
        Item item = new Item(name, 10, 20);
        assertAll("Product type identification",
            () -> assertEquals(legendary, GildedRoseService.isLegendary(item), "Legendary"),
            () -> assertEquals(brie, GildedRoseService.isAgedBrie(item), "Aged Brie"),
            () -> assertEquals(backstage, GildedRoseService.isBackstagePass(item), "Backstage pass"),
            () -> assertEquals(conjured, GildedRoseService.isConjured(item), "Conjured")
        );
    }

    private void assertQuality(String name, int newSellIn, int quality, int expected) {
        int originalSellIn = newSellIn + 1;
        Item item = new Item(name, originalSellIn, quality);
        assertEquals(expected, GildedRoseService.calculateNewQuality(item, newSellIn));
        assertAll(
            () -> assertEquals(quality, item.quality, "Quality"),
            () -> assertEquals(originalSellIn, item.sellIn, "SellIn"),
            () -> assertEquals(name, item.name, "Name")
        );
    }
}
