package notification_service.emailService;

import jakarta.annotation.PostConstruct;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }



    public void sendWelcomeEmail(String to, String name) {

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject("Welcome to MicroDemo 🎉");
        message.setText(
            "Hi " + name + ",\n\n" +
            "Your account has been created successfully.\n" +
            "Welcome to our platform!\n\n" +
            "Thanks,\nMicroDemo Team"
        );

        mailSender.send(message);
    }
}
