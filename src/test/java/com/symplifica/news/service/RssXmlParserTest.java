package com.symplifica.news.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RssXmlParserTest {

    private final RssXmlParser parser = new RssXmlParser();

    @Test
    void extractTitles_parsesChannelItems() {
        String xml =
                """
                <?xml version="1.0" encoding="UTF-8"?>
                <rss version="2.0"><channel>
                  <item><title><![CDATA[Primera noticia]]></title></item>
                  <item><title>Segunda noticia</title></item>
                </channel></rss>
                """;
        List<String> titles = parser.extractTitles(xml);
        assertEquals(List.of("Primera noticia", "Segunda noticia"), titles);
    }

    @Test
    void extractTitles_emptyFeed_returnsEmptyList() {
        String xml =
                """
                <?xml version="1.0" encoding="UTF-8"?>
                <rss version="2.0"><channel><title>Canal</title></channel></rss>
                """;
        List<String> titles = parser.extractTitles(xml);
        assertTrue(titles.isEmpty());
    }

    @Test
    void extractTitles_blankXml_returnsEmpty() {
        assertTrue(parser.extractTitles("   ").isEmpty());
    }
}
