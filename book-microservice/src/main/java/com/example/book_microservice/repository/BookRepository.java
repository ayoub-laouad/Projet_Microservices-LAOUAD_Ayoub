package com.example.book_microservice.repository;

import com.example.book_microservice.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    // JpaRepository fournit déjà findAll, save, findById, etc.
}