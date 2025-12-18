package com.example.microdemo.user_service.kafkaProducer;

import com.example.microdemo.user_service.dto.CreateUserRequest;
import com.example.microdemo.user_service.entity.UserEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class UserEventProducer {

    private final KafkaTemplate<String, UserCreatedEvent> kafkaTemplate;

    public UserEventProducer(KafkaTemplate<String, UserCreatedEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishUserCreatedEvent(UserEntity user) {
        UserCreatedEvent event = new UserCreatedEvent();
        event.setId(user.getId());
        event.setFirstName(user.getFirstName());
        event.setEmail(user.getEmail());
        kafkaTemplate.send("user-created-topic", event);
    }
}
