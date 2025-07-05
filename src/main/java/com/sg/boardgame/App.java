package com.sg.boardgame;

import java.util.Comparator;
import java.util.List;

public class App {
    public static void main(String[] args) {
        String query = args.length > 0 ? args[0] : "Catan";
        double minPrice = args.length > 1 ? parseDouble(args[1], 0) : 0;
        double maxPrice = args.length > 2 ? parseDouble(args[2], Double.MAX_VALUE) : Double.MAX_VALUE;

        SourceAggregator aggregator = new SourceAggregator();
        List<Listing> listings = aggregator.search(query);

        PriceFilter filter = new PriceFilter(minPrice, maxPrice);
        List<Listing> filtered = filter.apply(listings);
        filtered.sort(Comparator.comparingDouble(Listing::getPrice));

        for (Listing listing : filtered) {
            System.out.println(formatListing(listing));
        }
    }

    private static String formatListing(Listing listing) {
        return listing.getSource() + " | " + listing.getTitle() + " | S$" + String.format("%.2f", listing.getPrice()) + " | " + listing.getUrl();
    }

    private static double parseDouble(String value, double fallback) {
        try {
            return Double.parseDouble(value);
        } catch (NumberFormatException e) {
            return fallback;
        }
    }
}