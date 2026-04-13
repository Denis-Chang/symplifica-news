package com.symplifica.news.service;

import dev.langchain4j.model.chat.ChatModel;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class NewsSummaryService {

    static final String EDITOR_INSTRUCTIONS = """
            Eres editor de noticias. A partir únicamente de los titulares que recibes, redacta un resumen \
            en español con un máximo de 3 párrafos (separados por una línea en blanco), priorizando lo más \
            relevante. No inventes datos que no puedas inferir de los titulares.

            Titulares:
            """;

    private final ChatModel chatModel;

    public NewsSummaryService(ChatModel chatModel) {
        this.chatModel = chatModel;
    }

    public String summarizeTitles(List<String> titles) {
        if (titles == null || titles.isEmpty()) {
            return "";
        }
        return chatModel.chat(buildPrompt(titles));
    }

    public static String buildPrompt(List<String> titles) {
        String bloqueTitulares =
                titles.stream().map(t -> "- " + t).collect(Collectors.joining("\n"));
        return EDITOR_INSTRUCTIONS + "\n" + bloqueTitulares;
    }
}
