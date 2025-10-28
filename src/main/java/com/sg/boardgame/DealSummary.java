package com.sg.boardgame;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringJoiner;

public class DealSummary {
    private final List<Listing> listings;
    private final List<Listing> bestDeals;
    private final PriceStats stats;

    public DealSummary(List<Listing> listings, List<Listing> bestDeals, PriceStats stats) {
        this.listings = Collections.unmodifiableList(new ArrayList<>(listings));
        this.bestDeals = Collections.unmodifiableList(new ArrayList<>(bestDeals));
        this.stats = stats;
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

    public String formatBestDeals() {
        StringJoiner joiner = new StringJoiner("\n");
        for (Listing listing : bestDeals) {
            joiner.add(listing.getTitle() + " - " + listing.getSource() + " - $" + String.format("%.2f", listing.getNormalizedPrice()));
        }
        return joiner.toString();
    }

    @Override
    public String toString() {
        return "Deals=" + bestDeals.size() + ", Listings=" + listings.size() + ", Stats=" + stats;
    }
}
