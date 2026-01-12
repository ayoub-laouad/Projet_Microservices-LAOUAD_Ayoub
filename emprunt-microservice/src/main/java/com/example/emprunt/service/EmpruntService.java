package com.example.emprunt.service;

import com.example.emprunt.dto.EmpruntEvent;
import com.example.emprunt.model.Emprunt;
import com.example.emprunt.repository.EmpruntRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class EmpruntService {

    @Autowired
    private EmpruntRepository empruntRepository;

    // Injection de l'outil pour envoyer des messages Kafka
    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;

    public Emprunt creerEmprunt(Emprunt emprunt) {
        // 1. Sauvegarde en Base de Données (MySQL)
        Emprunt savedEmprunt = empruntRepository.save(emprunt);

        // 2. Création de l'objet "Message" à envoyer
        EmpruntEvent event = new EmpruntEvent();
        event.setEmpruntId(savedEmprunt.getId());
        event.setUserId(savedEmprunt.getUserId());
        event.setBookId(savedEmprunt.getBookId());
        event.setEventType("EMPRUNT_CREATED");
        event.setTimestamp(LocalDateTime.now().toString());

        // 3. Envoi du message dans le topic "emprunt-created"
        System.out.println(">>> Envoi de l'événement Kafka : " + event.getEventType());
        kafkaTemplate.send("emprunt-created", event);

        return savedEmprunt;
    }
}