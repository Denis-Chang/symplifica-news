package com.symplifica.news.service;

import com.symplifica.news.config.NewsMailProperties;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import java.io.UnsupportedEncodingException;
import java.time.LocalDate;
import java.util.List;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

@Service
public class NewsMailService {

    private final JavaMailSender mailSender;
    private final TemplateEngine mailTemplateEngine;
    private final NewsMailProperties mailProperties;

    public NewsMailService(
            JavaMailSender mailSender,
            TemplateEngine mailTemplateEngine,
            NewsMailProperties mailProperties) {
        this.mailSender = mailSender;
        this.mailTemplateEngine = mailTemplateEngine;
        this.mailProperties = mailProperties;
    }

    public void sendDigest(String summaryText, List<String> titles)
            throws MessagingException, UnsupportedEncodingException {
        Context ctx = new Context();
        ctx.setVariable("titles", titles);
        ctx.setVariable("summaryText", summaryText);
        String html = mailTemplateEngine.process("mail/news-digest", ctx);

        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
        helper.setFrom(mailProperties.getFrom(), "Symplifica Digest");
        helper.setTo(mailProperties.getRecipients().toArray(new String[0]));
        helper.setSubject(mailProperties.getSubjectPrefix() + LocalDate.now());
        helper.setText(html, true);
        mailSender.send(message);
    }
}
