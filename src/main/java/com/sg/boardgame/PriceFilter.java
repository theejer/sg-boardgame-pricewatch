package com.sg.boardgame;

import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

public class PriceFilter {
    public static List<Listing> filterByMaxPrice(List<Listing> listings, double maxPrice) {
        return listings.stream()
                .filter(listing -> listing.getPrice() <= maxPrice)
                .collect(Collectors.toList());
    }

    public static List<Listing> filterByKeyword(List<Listing> listings, String keyword) {
        String lower = keyword.toLowerCase(Locale.ROOT);
        return listings.stream()
                .filter(listing -> listing.getTitle().toLowerCase(Locale.ROOT).contains(lower))
                .collect(Collectors.toList());
    }
}
