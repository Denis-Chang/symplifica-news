package com.symplifica.news.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import dev.langchain4j.model.chat.ChatModel;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class NewsSummaryServiceTest {

    @Mock
    private ChatModel chatModel;

    @InjectMocks
    private NewsSummaryService newsSummaryService;

    @Test
    void summarizeTitles_invokesChatModelWithBuiltPrompt() {
        List<String> titles = List.of("Titular de prueba A", "Titular B");
        String prompt = NewsSummaryService.buildPrompt(titles);
        when(chatModel.chat(prompt)).thenReturn("Resumen simulado");
        String result = newsSummaryService.summarizeTitles(titles);
        assertEquals("Resumen simulado", result);
        verify(chatModel).chat(prompt);
    }

    @Test
    void summarizeTitles_emptyInput_skipsModel() {
        assertEquals("", newsSummaryService.summarizeTitles(List.of()));
        verifyNoInteractions(chatModel);
    }
}
