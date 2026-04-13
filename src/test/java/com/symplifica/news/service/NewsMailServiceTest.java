package com.symplifica.news.service;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.symplifica.news.config.MailTemplateConfig;
import com.symplifica.news.config.NewsMailProperties;
import jakarta.mail.Session;
import jakarta.mail.internet.MimeMessage;
import java.util.List;
import java.util.Properties;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.mail.javamail.JavaMailSender;
import org.thymeleaf.TemplateEngine;

class NewsMailServiceTest {

    @Test
    void sendDigest_buildsMimeMessageAndSends() throws Exception {
        JavaMailSender mailSender = Mockito.mock(JavaMailSender.class);
        Session session = Session.getInstance(new Properties());
        MimeMessage mimeMessage = new MimeMessage(session);
        when(mailSender.createMimeMessage()).thenReturn(mimeMessage);

        TemplateEngine engine = new MailTemplateConfig().mailTemplateEngine();
        NewsMailProperties props = new NewsMailProperties();
        props.setRecipients(List.of("dest@example.com"));
        props.setFrom("digest@example.com");
        props.setSubjectPrefix("Prefijo — ");

        NewsMailService service = new NewsMailService(mailSender, engine, props);
        service.sendDigest("Párrafo resumen", List.of("Titular 1"));

        verify(mailSender).send(any(MimeMessage.class));
    }
}
