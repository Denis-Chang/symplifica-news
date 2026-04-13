package com.symplifica.news.job;

import com.symplifica.news.service.NewsDigestOrchestrator;
import org.jobrunr.jobs.annotations.Recurring;
import org.springframework.stereotype.Component;

@Component
public class NewsHourlyJob {

    private final NewsDigestOrchestrator orchestrator;

    public NewsHourlyJob(NewsDigestOrchestrator orchestrator) {
        this.orchestrator = orchestrator;
    }

    /** Cada hora en el minuto 0 (cron JobRunr: minuto hora día mes día-semana). */
    @Recurring(id = "news-rss-hourly", cron = "0 * * * *")
    public void runDigest() {
        orchestrator.runHourlyDigest();
    }
}
