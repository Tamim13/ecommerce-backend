package com.example.ecommerce.backend.mail;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class MailServiceImpl implements MailService {

    @Autowired
    @SuppressWarnings("SpringJavaInjectionPointsAutowiringInspection")
    private JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromEmail;

    @Override
    public void sendOrderConfirmationEmail(String toEmail, String orderInfo, String paymentInfo) {
        SimpleMailMessage message = new SimpleMailMessage();

        message.setFrom(fromEmail); // Explicitly setting your business email address
        message.setTo(toEmail);
        message.setSubject("Order Confirmation - Sparkstride Marketing");

        String emailBody = String.format(
                "Thank you for your business!\n\n" +
                        "=== Order Information ===\n%s\n\n" +
                        "=== Payment Information ===\n%s\n\n" +
                        "If you have any questions, reply directly to this email.",
                orderInfo, paymentInfo
        );

        message.setText(emailBody);

        mailSender.send(message);
    }
}