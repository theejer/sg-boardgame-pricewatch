package com.sg.boardgame;

import java.util.List;

public class App {
    public static void main(String[] args) {
        String query = args.length > 0 ? args[0] : "catan";
        Double maxPrice = args.length > 1 ? tryParseDouble(args[1]) : null;

        SourceAggregator aggregator = new SourceAggregator();
        List<Listing> listings = aggregator.search(query);

        if (maxPrice != null) {
            PriceFilter filter = new PriceFilter();
            listings = filter.filterByMaxPrice(listings, maxPrice);
        }

        List<Listing> bestDeals = DealSelector.pickBestDeals(listings);
        for (Listing listing : bestDeals) {
            System.out.println(listing);
        }
    }

    private static Double tryParseDouble(String value) {
        try {
            return Double.parseDouble(value);
        } catch (Exception e) {
            return null;
        }
    }
}
