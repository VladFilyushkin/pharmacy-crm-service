package com.vladislav.service.impl;

import com.vladislav.dto.event.PharmacyStateEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class PharmacyEventService {

  private final KafkaTemplate<String, PharmacyStateEvent> kafkaTemplate;

  @Value("${pharmacy-service.kafka.topics.pharmacy-topic}")
  private String topic;

  public void sendEvent(PharmacyStateEvent event) {
    log.info("Sending event to topic {}", topic);
    kafkaTemplate.send(topic, event)
        .whenComplete((result, ex) -> {
          if (ex != null) {
            log.error("Failed to send event: {}", ex.getMessage());
          } else {
            log.info("Event sent, offset: {}", result.getRecordMetadata().offset());
          }
        });
  }
}
