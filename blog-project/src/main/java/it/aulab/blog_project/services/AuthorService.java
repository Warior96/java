package it.aulab.blog_project.services;

import java.util.List;

import it.aulab.blog_project.dtos.AuthorDto;
import it.aulab.blog_project.models.Author;

public interface AuthorService {

    // recuperare tutti record
    List<AuthorDto> readAll();

    // recuperare record tramite id
    AuthorDto read(Long id);

    // recuperare record tramite firstname
    List<AuthorDto> read(String firstname);

    // recuperare record tramite firstname e lastname
    List<AuthorDto> read(String firstname, String lastname);

    // creare record
    AuthorDto create(Author author);

    // aggiornare record
    AuthorDto update(Long id, Author author);

    // eliminare record
    void delete(Long id);
}
