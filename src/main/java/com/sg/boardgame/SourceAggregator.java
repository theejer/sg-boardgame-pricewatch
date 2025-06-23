package com.sg.boardgame;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class SourceAggregator {
    public List<Listing> search(String query) {
        return Stream.of(fromCarousell(query), fromShopee(query), fromLazada(query))
                .flatMap(List::stream)
                .collect(Collectors.toList());
    }

    private List<Listing> fromCarousell(String query) {
        List<Listing> listings = new ArrayList<>();
        listings.add(new Listing(query + " Classic", 68.0, "Carousell", "https://carousell.sg/item/123"));
        listings.add(new Listing(query + " Deluxe", 92.0, "Carousell", "https://carousell.sg/item/456"));
        return listings;
    }

    private List<Listing> fromShopee(String query) {
        List<Listing> listings = new ArrayList<>();
        listings.add(new Listing(query + " Retail", 74.5, "Shopee", "https://shopee.sg/item/789"));
        listings.add(new Listing(query + " Bundle", 99.0, "Shopee", "https://shopee.sg/item/321"));
        return listings;
    }

    private List<Listing> fromLazada(String query) {
        List<Listing> listings = new ArrayList<>();
        listings.add(new Listing(query + " Standard", 71.0, "Lazada", "https://lazada.sg/item/654"));
        return listings;
    }
}
