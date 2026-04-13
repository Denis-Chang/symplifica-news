package com.symplifica.news.service;

@FunctionalInterface
public interface RssHttpClient {

    String getBody(String url);
}
