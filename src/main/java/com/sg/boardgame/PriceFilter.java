package com.sg.boardgame;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class PriceFilter {
    public List<Listing> filter(List<Listing> listings, SearchCriteria criteria) {
        if (listings == null || listings.isEmpty()) {
            return Collections.emptyList();
        }
        if (criteria == null) {
            return listings;
        }
        Double min = criteria.getMinPrice();
        Double max = criteria.getMaxPrice();
        if (min != null && max != null && min > max) {
            double temp = min;
            min = max;
            max = temp;
        }
        Double minPrice = min;
        Double maxPrice = max;
        return listings.stream()
                .filter(listing -> {
                    double price = listing.getPrice();
                    if (price <= 0) {
                        return false;
                    }
                    if (minPrice != null && price < minPrice) {
                        return false;
                    }
                    if (maxPrice != null && price > maxPrice) {
                        return false;
                    }
                    return true;
                })
                .collect(Collectors.toList());
    }
}
