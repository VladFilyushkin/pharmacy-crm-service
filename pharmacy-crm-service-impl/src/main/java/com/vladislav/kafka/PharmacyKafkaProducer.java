package com.vladislav.kafka;

import com.vladislav.dto.event.PharmacyEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class PharmacyKafkaProducer {

  private final KafkaTemplate<String, PharmacyEvent> kafkaTemplate;

  public void sendEvent(String topic, PharmacyEvent event) {
    log.info("Sending event to topic {}", topic);
    kafkaTemplate.send(topic, event.getPharmacyId().toString(), event)
        .whenComplete((result, ex) -> {
          if (ex != null) {
            log.error("Failed to send event: {}", ex.getMessage());
          } else {
            log.info("Event sent, offset: {}", result.getRecordMetadata().offset());
          }
        });
  }
}
