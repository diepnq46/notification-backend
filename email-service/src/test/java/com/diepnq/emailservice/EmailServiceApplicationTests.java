package com.diepnq.emailservice;

import com.diepnq.emailservice.utils.EmailUtil;
import jakarta.mail.MessagingException;
import java.io.UnsupportedEncodingException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class EmailServiceApplicationTests {
  @Autowired
  private EmailUtil emailUtil;

  @Test
  void contextLoads() {
  }

  @Test
  public void sendEmailTest() {
    String from = "DiepNQ4 Service";
    String to = "diep4451022@gmail.com";
    String subject = "DiepNQ4 Service subject";
    String body = "DiepNQ4 Service body";

    try {
      emailUtil.sendEmail(from, to, subject, body, false);
    } catch (MessagingException | UnsupportedEncodingException e) {
      throw new RuntimeException(e);
    }
  }
}
