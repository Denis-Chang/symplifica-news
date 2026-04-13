package com.symplifica.news.service;

import com.symplifica.news.entity.NewsJobLog;
import com.symplifica.news.repository.NewsJobLogRepository;
import jakarta.mail.MessagingException;
import java.io.UnsupportedEncodingException;
import java.time.Instant;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class NewsDigestOrchestrator {

    private static final Logger log = LoggerFactory.getLogger(NewsDigestOrchestrator.class);
    private static final int PREVIEW_MAX = 480;

    private final RssFeedReaderService rssFeedReaderService;
    private final NewsSummaryService newsSummaryService;
    private final NewsMailService newsMailService;
    private final NewsJobLogRepository newsJobLogRepository;

    public NewsDigestOrchestrator(
            RssFeedReaderService rssFeedReaderService,
            NewsSummaryService newsSummaryService,
            NewsMailService newsMailService,
            NewsJobLogRepository newsJobLogRepository) {
        this.rssFeedReaderService = rssFeedReaderService;
        this.newsSummaryService = newsSummaryService;
        this.newsMailService = newsMailService;
        this.newsJobLogRepository = newsJobLogRepository;
    }

    @Transactional
    public void runHourlyDigest() {
        NewsJobLog row = new NewsJobLog();
        row.setEjecutadoEn(Instant.now());
        try {
            List<String> titles = rssFeedReaderService.fetchLatestTitles();
            row.setTitulosCount(titles.size());
            if (titles.isEmpty()) {
                row.setExito(true);
                row.setResumenPreview(null);
                newsJobLogRepository.save(row);
                log.info("Job noticias: feed sin titulares, no se envía correo.");
                return;
            }
            String summary = newsSummaryService.summarizeTitles(titles);
            row.setResumenPreview(preview(summary));
            newsMailService.sendDigest(summary, titles);
            row.setExito(true);
            newsJobLogRepository.save(row);
            log.info("Job noticias completado: {} titulares.", titles.size());
        } catch (MessagingException | UnsupportedEncodingException e) {
            persistFailure(row, e);
        } catch (RuntimeException e) {
            persistFailure(row, e);
        }
    }

    private void persistFailure(NewsJobLog row, Exception e) {
        log.error("Job noticias falló", e);
        row.setExito(false);
        row.setMensajeError(e.getMessage());
        newsJobLogRepository.save(row);
    }

    private static String preview(String summary) {
        if (summary == null) {
            return null;
        }
        String t = summary.replace("\r\n", "\n").trim();
        if (t.length() <= PREVIEW_MAX) {
            return t;
        }
        return t.substring(0, PREVIEW_MAX) + "...";
    }
}
