package com.symplifica.news.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class RssFeedReaderService {

    private final RssHttpClient rssHttpClient;
    private final RssXmlParser rssXmlParser;
    private final String rssUrl;

    public RssFeedReaderService(
            RssHttpClient rssHttpClient,
            RssXmlParser rssXmlParser,
            @Value("${news.rss.url}") String rssUrl) {
        this.rssHttpClient = rssHttpClient;
        this.rssXmlParser = rssXmlParser;
        this.rssUrl = rssUrl;
    }

    public List<String> fetchLatestTitles() {
        String xml = rssHttpClient.getBody(rssUrl);
        return rssXmlParser.extractTitles(xml);
    }
}
