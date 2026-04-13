package com.symplifica.news.repository;

import com.symplifica.news.entity.NewsJobLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NewsJobLogRepository extends JpaRepository<NewsJobLog, Long> {}
