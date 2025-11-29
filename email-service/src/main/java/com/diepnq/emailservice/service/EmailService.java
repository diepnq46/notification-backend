package com.diepnq.emailservice.service;

import com.diepnq.emailservice.event.MessageEmailEvent;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmailService {

  private final JavaMailSender mailSender;

  @KafkaListener(topics = "${topic-kafka}", groupId = "notify-consumer")
  public void handleMessage(MessageEmailEvent message) {
    try {
      MimeMessage mimeMessage = mailSender.createMimeMessage();
      MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage);
      mimeMessageHelper.setFrom(message.getFrom());
      mimeMessageHelper.setTo(message.getTo());
      mimeMessageHelper.setSubject(message.getSubject());
      if (message.getCc() != null && message.getCc().isEmpty()) {
        mimeMessageHelper.setCc((String[]) message.getCc().toArray());
      }
      mimeMessageHelper.setText(message.getTemplate(), message.isHtml());

      log.info("[SENDING] Sending email to address:" + message.getTo());
      mailSender.send(mimeMessage);
      log.info("[DONE] Email sent to address:" + message.getTo());
    } catch (MessagingException e) {
      log.error("[ERROR] Error in sending email to address:" + message.getTo(), e);
    }
  }
}
