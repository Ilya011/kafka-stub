package org.example.kafka_stub.repository;

import org.example.kafka_stub.entity.MessageRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MessageRepository extends JpaRepository<MessageRecord, Long> {
}
