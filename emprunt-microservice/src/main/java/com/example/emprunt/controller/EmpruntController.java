package com.example.emprunt.controller;

import com.example.emprunt.model.Emprunt;
import com.example.emprunt.repository.EmpruntRepository;
import com.example.emprunt.service.EmpruntService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/emprunts")
public class EmpruntController {

    @Autowired
    private EmpruntRepository empruntRepository;

    @Autowired
    private EmpruntService empruntService;

    @PostMapping
    public Emprunt creerEmprunt(@RequestBody Emprunt emprunt) {
        // Logique de dates
        if (emprunt.getDateEmprunt() == null) {
            emprunt.setDateEmprunt(LocalDate.now());
        }
        // On calcule la date de retour si elle n'est pas fournie
        if (emprunt.getDateRetourPrevue() == null) {
            emprunt.setDateRetourPrevue(emprunt.getDateEmprunt().plusWeeks(2));
        }

        // Appel du service qui va Sauvegarder ET envoyer le message Kafka
        return empruntService.creerEmprunt(emprunt);
    }

    public List<Emprunt> findAll() {
        return empruntRepository.findAll();
    }

    // Méthode pour récupérer les emprunts d'un utilisateur spécifique
    public List<Emprunt> findByUserId(Long userId) {
        return empruntRepository.findByUserId(userId);
    }
}