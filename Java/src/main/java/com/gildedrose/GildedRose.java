package com.gildedrose;

import com.gildedrose.service.GildedRoseService;

class GildedRose {
    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (Item item : items) {
            int newSellIn = GildedRoseService.calculateNewSellIn(item);
            int newQuality = GildedRoseService.calculateNewQuality(item, newSellIn);
            item.sellIn = newSellIn;
            item.quality = newQuality;
        }
    }
}
