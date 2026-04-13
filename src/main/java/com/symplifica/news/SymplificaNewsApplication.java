package com.symplifica.news;

import com.symplifica.news.config.NewsMailProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(NewsMailProperties.class)
public class SymplificaNewsApplication {

    public static void main(String[] args) {
        SpringApplication.run(SymplificaNewsApplication.class, args);
    }
}
