package com.sg.boardgame;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class DealSelector {
    public static List<Listing> pickBestDeals(List<Listing> listings) {
        Map<String, Listing> bestByTitle = new LinkedHashMap<>();
        for (Listing listing : listings) {
            String key = normalizeTitle(listing.getTitle());
            Listing current = bestByTitle.get(key);
            if (current == null || listing.getPrice() < current.getPrice()) {
                bestByTitle.put(key, listing);
            }
        }
        return new ArrayList<>(bestByTitle.values());
    }

    private static String normalizeTitle(String title) {
        if (title == null) {
            return "";
        }
        return title.trim().toLowerCase();
    }
}
