package com.akbyk.i2iacademyspringboot3.persistence.repo;

import java.util.List;

import com.akbyk.i2iacademyspringboot3.persistence.model.Book;
import org.springframework.data.repository.CrudRepository;


public interface BookRepository extends CrudRepository<Book, Long> {
    List<Book> findByTitle(String title);
}