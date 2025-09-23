package com.sg.boardgame;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DealSummary {
    private final String query;
    private final List<Listing> listings;
    private final List<Listing> bestDeals;
    private final PriceStats stats;

    public DealSummary(String query, List<Listing> listings, List<Listing> bestDeals, PriceStats stats) {
        this.query = query;
        this.listings = Collections.unmodifiableList(new ArrayList<>(listings));
        this.bestDeals = Collections.unmodifiableList(new ArrayList<>(bestDeals));
        this.stats = stats;
    }

    public DealSummary(String query, List<Listing> listings, PriceStats stats) {
        this(query, listings, listings, stats);
    }

    public String getQuery() {
        return query;
    }

    public List<Listing> getListings() {
        return listings;
    }

    public List<Listing> getBestDeals() {
        return bestDeals;
    }

    public PriceStats getStats() {
        return stats;
    }

    public double getMedianPrice() {
        return stats.getMedianPrice();
    }
}
