package com.sg.boardgame;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class DealSelector {
    private final PriceFilter priceFilter;

    public DealSelector() {
        this(new PriceFilter());
    }

    public DealSelector(PriceFilter priceFilter) {
        this.priceFilter = Objects.requireNonNull(priceFilter);
    }

    public DealSummary selectDeals(List<Listing> listings, SearchCriteria criteria) {
        List<Listing> filtered = priceFilter.filter(listings, criteria);
        List<Listing> sorted = sortByPrice(filtered);
        PriceStats stats = PriceStats.fromListings(sorted);
        return new DealSummary(sorted, stats);
    }

    private List<Listing> sortByPrice(List<Listing> listings) {
        return listings.stream()
                .sorted(Comparator.comparingDouble(Listing::getPrice)
                        .thenComparing(Listing::getTitle, String.CASE_INSENSITIVE_ORDER))
                .collect(Collectors.toList());
    }
}
