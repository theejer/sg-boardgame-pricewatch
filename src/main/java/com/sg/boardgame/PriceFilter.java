package com.sg.boardgame;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class PriceFilter {
    private final double minPrice;
    private final double maxPrice;

    public PriceFilter(double minPrice, double maxPrice) {
        this.minPrice = minPrice;
        this.maxPrice = maxPrice;
    }

    public List<Listing> apply(List<Listing> listings) {
        if (listings == null || listings.isEmpty()) {
            return Collections.emptyList();
        }
        return listings.stream()
                .filter(this::matches)
                .collect(Collectors.toList());
    }

    public boolean matches(Listing listing) {
        if (listing == null) {
            return false;
        }
        double price = listing.getPrice();
        return price >= minPrice && price <= maxPrice;
    }
}