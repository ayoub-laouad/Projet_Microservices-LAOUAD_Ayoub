package com.example.notification_service.service;

import com.example.notification_service.dto.EmpruntEvent; // Assurez-vous d'avoir créé ce DTO ici aussi
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationListener {

    @KafkaListener(topics = "emprunt-created", groupId = "notification-group")
    public void handleNotification(EmpruntEvent event) {
        // C'est ici que la magie opère !
        System.out.println("=================================================");
        System.out.println("📧 NOTIFICATION REÇUE ");
        System.out.println("Livre ID " + event.getBookId() + " a été emprunté.");
        System.out.println("Utilisateur ID : " + event.getUserId());
        System.out.println("Date : " + event.getTimestamp());
        System.out.println(">> Envoi d'un email de confirmation (simulation)...");
        System.out.println("=================================================");
    }
}