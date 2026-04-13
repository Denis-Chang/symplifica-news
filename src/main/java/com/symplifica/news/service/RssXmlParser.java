package com.symplifica.news.service;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.springframework.stereotype.Component;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

@Component
public class RssXmlParser {

    public List<String> extractTitles(String xml) {
        if (xml == null || xml.isBlank()) {
            return List.of();
        }
        try {
            return extractTitles(new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8)));
        } catch (IOException | SAXException | ParserConfigurationException e) {
            throw new IllegalArgumentException("XML RSS inválido o ilegible", e);
        }
    }

    public List<String> extractTitles(InputStream xmlStream)
            throws ParserConfigurationException, IOException, SAXException {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setNamespaceAware(true);
        factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
        factory.setFeature("http://xml.org/sax/features/external-general-entities", false);
        factory.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
        Document doc = factory.newDocumentBuilder().parse(xmlStream);
        NodeList items = doc.getElementsByTagName("item");
        List<String> titles = new ArrayList<>();
        for (int i = 0; i < items.getLength(); i++) {
            Node node = items.item(i);
            if (!(node instanceof Element item)) {
                continue;
            }
            String title = firstChildText(item, "title");
            if (title != null && !title.isBlank()) {
                titles.add(title.trim());
            }
        }
        return titles;
    }

    private static String firstChildText(Element parent, String tag) {
        NodeList nodes = parent.getElementsByTagName(tag);
        if (nodes.getLength() == 0) {
            return null;
        }
        Node n = nodes.item(0);
        return n.getTextContent();
    }
}
