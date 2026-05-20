package com.example.ecommerce.backend.mail;
public interface MailService {
    void sendOrderConfirmationEmail(String toEmail, String orderInfo, String paymentInfo);
}
