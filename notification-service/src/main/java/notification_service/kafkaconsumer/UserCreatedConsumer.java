package notification_service.kafkaconsumer;

import notification_service.dto.UserCreatedEvent;
import notification_service.emailService.EmailService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class UserCreatedConsumer {

    private final EmailService emailService;

    public UserCreatedConsumer(EmailService emailService) {
        this.emailService = emailService;
    }

    @KafkaListener(
        topics = "user-created-topic",
        groupId = "notification-group"
    )
    public void consume(UserCreatedEvent event) {

        System.out.println("Received event: " + event.getEmail());

        emailService.sendWelcomeEmail(
                event.getEmail(),
                event.getFirstName()
        );
    }
}
