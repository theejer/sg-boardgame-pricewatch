package com.sg.boardgame;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class App {
	public static void main(String[] args) {
		if (args.length == 0) {
			printUsage();
			return;
		}
		String query = args[0];
		Map<String, String> options = parseOptions(Arrays.copyOfRange(args, 1, args.length));
		double maxPrice = options.containsKey("max") ? Double.parseDouble(options.get("max")) : Double.MAX_VALUE;
		String sourceFilter = options.getOrDefault("source", "").trim();

		Aggregator aggregator = new Aggregator(Arrays.asList(
			new CarousellFetcher(),
			new ShopeeFetcher(),
			new LazadaFetcher()
		));

		List<Listing> listings = aggregator.search(query);
		if (!sourceFilter.isEmpty()) {
			listings = listings.stream()
				.filter(l -> l.getSource().equalsIgnoreCase(sourceFilter))
				.collect(Collectors.toList());
		}
		listings = listings.stream()
			.filter(l -> l.getPriceSgd() <= maxPrice)
			.sorted(Comparator.comparingDouble(Listing::getPriceSgd))
			.collect(Collectors.toList());

		if (listings.isEmpty()) {
			System.out.println("No listings found");
			return;
		}

		System.out.println("Best deals for \"" + query + "\"");
		for (Listing listing : listings) {
			System.out.println(listing.toDisplayString());
		}
	}

	private static void printUsage() {
		System.out.println("Usage: java -jar sg-boardgame-pricewatch.jar \"game name\" [--max=50] [--source=Carousell]");
	}

	private static Map<String, String> parseOptions(String[] args) {
		Map<String, String> map = new HashMap<>();
		for (String arg : args) {
			if (arg.startsWith("--")) {
				String[] parts = arg.substring(2).split("=", 2);
				if (parts.length == 2) {
					map.put(parts[0], parts[1]);
				}
			}
		}
		return map;
	}
}

interface Fetcher {
	List<Listing> fetch(String query);
}

class Aggregator {
	private final List<Fetcher> fetchers;

	Aggregator(List<Fetcher> fetchers) {
		this.fetchers = fetchers;
	}

	List<Listing> search(String query) {
		List<Listing> results = new ArrayList<>();
		for (Fetcher fetcher : fetchers) {
			results.addAll(fetcher.fetch(query));
		}
		return results;
	}
}

class CarousellFetcher implements Fetcher {
	public List<Listing> fetch(String query) {
		List<Listing> all = Arrays.asList(
			new Listing("Carousell", "Catan Base Game", 45.0, "https://carousell.sg/p/catan-base"),
			new Listing("Carousell", "Wingspan Board Game", 65.0, "https://carousell.sg/p/wingspan"),
			new Listing("Carousell", "Azul Board Game", 38.0, "https://carousell.sg/p/azul")
		);
		return filterByQuery(all, query);
	}

	private List<Listing> filterByQuery(List<Listing> listings, String query) {
		String q = query.toLowerCase();
		return listings.stream().filter(l -> l.getTitle().toLowerCase().contains(q)).collect(Collectors.toList());
	}
}

class ShopeeFetcher implements Fetcher {
	public List<Listing> fetch(String query) {
		List<Listing> all = Arrays.asList(
			new Listing("Shopee", "Catan 5-6 Player Extension", 29.9, "https://shopee.sg/p/catan-extension"),
			new Listing("Shopee", "Wingspan Asia", 59.0, "https://shopee.sg/p/wingspan-asia"),
			new Listing("Shopee", "Azul: Summer Pavilion", 52.0, "https://shopee.sg/p/azul-summer")
		);
		return filterByQuery(all, query);
	}

	private List<Listing> filterByQuery(List<Listing> listings, String query) {
		String q = query.toLowerCase();
		return listings.stream().filter(l -> l.getTitle().toLowerCase().contains(q)).collect(Collectors.toList());
	}
}

class LazadaFetcher implements Fetcher {
	public List<Listing> fetch(String query) {
		List<Listing> all = Arrays.asList(
			new Listing("Lazada", "Catan Junior", 32.0, "https://lazada.sg/p/catan-junior"),
			new Listing("Lazada", "Wingspan European Expansion", 55.0, "https://lazada.sg/p/wingspan-euro"),
			new Listing("Lazada", "Azul: Stained Glass", 49.0, "https://lazada.sg/p/azul-stained")
		);
		return filterByQuery(all, query);
	}

	private List<Listing> filterByQuery(List<Listing> listings, String query) {
		String q = query.toLowerCase();
		return listings.stream().filter(l -> l.getTitle().toLowerCase().contains(q)).collect(Collectors.toList());
	}
}
