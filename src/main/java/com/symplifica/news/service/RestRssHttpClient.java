package com.symplifica.news.service;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class RestRssHttpClient implements RssHttpClient {

    private final RestClient restClient;

    public RestRssHttpClient(RestClient.Builder restClientBuilder) {
        this.restClient = restClientBuilder.build();
    }

    @Override
    public String getBody(String url) {
        return restClient.get().uri(url).retrieve().body(String.class);
    }
}
