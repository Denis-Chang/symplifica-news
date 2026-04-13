package com.symplifica.news.web;

import com.symplifica.news.repository.NewsJobLogRepository;
import com.symplifica.news.web.dto.NewsJobLogResponse;
import java.util.List;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/news-job-logs")
public class NewsJobLogController {

    private final NewsJobLogRepository newsJobLogRepository;

    public NewsJobLogController(NewsJobLogRepository newsJobLogRepository) {
        this.newsJobLogRepository = newsJobLogRepository;
    }

    @GetMapping
    public List<NewsJobLogResponse> recent() {
        var page = PageRequest.of(0, 50, Sort.by(Sort.Direction.DESC, "id"));
        return newsJobLogRepository.findAll(page).stream().map(NewsJobLogResponse::fromEntity).toList();
    }
}
