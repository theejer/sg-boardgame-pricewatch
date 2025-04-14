package com.sg.boardgame;

public class Listing {
	private final String source;
	private final String title;
	private final double priceSgd;
	private final String url;

	public Listing(String source, String title, double priceSgd, String url) {
		this.source = source;
		this.title = title;
		this.priceSgd = priceSgd;
		this.url = url;
	}

	public String getSource() {
		return source;
	}

	public String getTitle() {
		return title;
	}

	public double getPriceSgd() {
		return priceSgd;
	}

	public String getUrl() {
		return url;
	}

	public String toDisplayString() {
		return source + " | " + title + " | SGD " + String.format("%.2f", priceSgd) + " | " + url;
	}
}
