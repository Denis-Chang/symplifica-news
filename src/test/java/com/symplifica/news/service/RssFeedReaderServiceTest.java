package com.symplifica.news.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class RssFeedReaderServiceTest {

    @Mock
    private RssHttpClient rssHttpClient;

    private final RssXmlParser rssXmlParser = new RssXmlParser();

    @Test
    void fetchLatestTitles_usesConfiguredUrlAndParser() {
        String xml =
                """
                <?xml version="1.0" encoding="UTF-8"?>
                <rss version="2.0"><channel>
                  <item><title>Desde mock</title></item>
                </channel></rss>
                """;
        String url = "http://ejemplo.test/feed.xml";
        when(rssHttpClient.getBody(url)).thenReturn(xml);

        RssFeedReaderService service = new RssFeedReaderService(rssHttpClient, rssXmlParser, url);
        assertEquals(List.of("Desde mock"), service.fetchLatestTitles());
        verify(rssHttpClient).getBody(eq(url));
    }
}
