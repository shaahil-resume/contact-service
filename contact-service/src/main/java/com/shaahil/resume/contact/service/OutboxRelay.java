package com.shaahil.resume.contact.service;

import com.shaahil.resume.contact.entity.Outbox;
import com.shaahil.resume.contact.repository.OutboxRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OutboxRelay {

    private final OutboxRepository outboxRepository;
    private final KafkaTemplate<String, String> kafkaTemplate;
    private static final Logger logger = LoggerFactory.getLogger(OutboxRelay.class);

    @Scheduled(fixedDelay = 5000)
    public void outboxRelay() {
        List<Outbox> unpublishedData = outboxRepository.findByPublished(false);
        if(!unpublishedData.isEmpty()){
            unpublishedData.forEach(outbox -> {
                kafkaTemplate.send(outbox.getEventType(), outbox.getPayload());
                outbox.setPublished(true);
                outboxRepository.save(outbox);
            });
        }else{
            logger.info("No new contact messages found...");
        }

    }

}
