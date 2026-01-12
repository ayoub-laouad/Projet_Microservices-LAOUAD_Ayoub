package com.example.emprunt.repository;

import com.example.emprunt.model.Emprunt;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EmpruntRepository extends JpaRepository<Emprunt, Long> {
    // Spring Data JPA générera automatiquement la requête grâce au nom de la méthode
    List<Emprunt> findByUserId(Long userId);
}