package com.diepnq.emailservice.event;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MessageEmailEvent {
  private String from;
  private String to;
  private String subject;
  private String template;
  private List<String> cc;
  private boolean isHtml = false;
}
