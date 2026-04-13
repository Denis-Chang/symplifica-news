package com.symplifica.news.service;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.symplifica.news.repository.NewsJobLogRepository;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class NewsDigestOrchestratorTest {

    @Mock
    private RssFeedReaderService rssFeedReaderService;

    @Mock
    private NewsSummaryService newsSummaryService;

    @Mock
    private NewsMailService newsMailService;

    @Mock
    private NewsJobLogRepository newsJobLogRepository;

    @InjectMocks
    private NewsDigestOrchestrator newsDigestOrchestrator;

    @Test
    void runHourlyDigest_emptyFeed_skipsLlmAndMail() throws Exception {
        when(rssFeedReaderService.fetchLatestTitles()).thenReturn(List.of());
        newsDigestOrchestrator.runHourlyDigest();
        verify(newsSummaryService, never()).summarizeTitles(any());
        verify(newsMailService, never()).sendDigest(any(), any());
        verify(newsJobLogRepository).save(any());
    }

    @Test
    void runHourlyDigest_withTitles_summarizesAndSendsMail() throws Exception {
        when(rssFeedReaderService.fetchLatestTitles()).thenReturn(List.of("A", "B"));
        when(newsSummaryService.summarizeTitles(anyList())).thenReturn("Resumen");
        newsDigestOrchestrator.runHourlyDigest();
        verify(newsMailService)
                .sendDigest(
                        eq("Resumen"),
                        argThat((List<String> l) -> l.size() == 2 && l.contains("A") && l.contains("B")));
        verify(newsJobLogRepository).save(any());
    }
}
