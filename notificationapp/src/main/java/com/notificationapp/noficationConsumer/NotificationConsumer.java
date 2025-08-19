package com.notificationapp.noficationConsumer;

import com.orderapp.dto.OrderDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class NotificationConsumer
{
    @Autowired
    private JavaMailSender mailSender;

    @KafkaListener(topics = "order-notification-topic", groupId = "order-topic-group-id")
    public void consumer(OrderDto order)
    {
        System.out.println("***************************");
        System.out.println("Received message: " + order);

        System.out.println("***************************");
        if (order.getCustomerEmail() != null && !order.getCustomerEmail().isEmpty()) {
            sendEmail(order.getCustomerEmail(), "Order Confirmation",
                    "Dear Customer,\n\nYour order with ID " + order.getOrderId() + " has been received.\n" +
                            "Order Details: " + order + "\n\nThank you for shopping with us!");
        } else {
            System.out.println("Customer email not found. Skipping email notification.");
        }
    }
    public void sendEmail(String to, String subject, String text) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject(subject);
        message.setText(text);
        message.setFrom("talasilalasya@gmail.com");

        mailSender.send(message);
        System.out.println("Email sent successfully to " + to);
    }
}
