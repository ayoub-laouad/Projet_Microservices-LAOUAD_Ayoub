package com.example.emprunt.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Emprunt {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;        // ID de l'emprunteur
    private Long bookId;        // ID du livre emprunté
    private LocalDate dateEmprunt;
    private LocalDate dateRetourPrevue;

    // Constructeur vide (obligatoire pour JPA)
    public Emprunt() {
    }

    // Constructeur complet
    public Emprunt(Long userId, Long bookId, LocalDate dateEmprunt, LocalDate dateRetourPrevue) {
        this.userId = userId;
        this.bookId = bookId;
        this.dateEmprunt = dateEmprunt;
        this.dateRetourPrevue = dateRetourPrevue;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public Long getBookId() { return bookId; }
    public void setBookId(Long bookId) { this.bookId = bookId; }
    public LocalDate getDateEmprunt() { return dateEmprunt; }
    public void setDateEmprunt(LocalDate dateEmprunt) { this.dateEmprunt = dateEmprunt; }
    public LocalDate getDateRetourPrevue() { return dateRetourPrevue; }
    public void setDateRetourPrevue(LocalDate dateRetourPrevue) { this.dateRetourPrevue = dateRetourPrevue; }
}