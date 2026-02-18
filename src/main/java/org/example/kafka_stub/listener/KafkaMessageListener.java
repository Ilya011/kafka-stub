
package org.example.kafka_stub.listener;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.kafka_stub.entity.MessageRecord;
import org.example.kafka_stub.repository.MessageRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class KafkaMessageListener {

    private static final Logger log = LoggerFactory.getLogger(KafkaMessageListener.class);
    private final MessageRepository repository;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public KafkaMessageListener(MessageRepository repository) {
        this.repository = repository;
    }

    @KafkaListener(topics = "test-topic", groupId = "kafka-stub-group")
    public void listen(String message) {
        try {
            JsonNode json = objectMapper.readTree(message);

            MessageRecord record = new MessageRecord();
            record.setMsgId(json.get("msg_id").asText());
            record.setFullName(json.get("full_name").asText());
            record.setInn(json.get("inn").asText());
            record.setTime(LocalDateTime.now());

            repository.save(record);
            log.info("Saved: {}", record.getMsgId());

        } catch (Exception e) {
            log.error("Error processing message: {}", e.getMessage());
        }
    }
}
