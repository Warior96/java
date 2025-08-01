package it.aulab.blog_project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import it.aulab.blog_project.dtos.AuthorDto;
import it.aulab.blog_project.models.Author;
import it.aulab.blog_project.services.AuthorService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/authors")
public class AuthorRestController {

    @Autowired
    AuthorService authorService;

    // rotta GET
    @GetMapping
    public List<AuthorDto> getAllAuthors() {
        return authorService.readAll();
    }

    // rotta GET parametrica
    @GetMapping("{id}")
    public AuthorDto getAuthor(@PathVariable("id") Long id) {
        return authorService.read(id);
    }

    // rotta POST
    @PostMapping
    public AuthorDto createAuthor(@RequestBody Author author) {
        return authorService.create(author);
    }

    // rotta PUT parametrica
    @PutMapping("{id}")
    public AuthorDto updateAuthor(@PathVariable("id") Long id, @RequestBody Author author) {
        return authorService.update(id, author);
    }

    // rotta DELETE parametrica
    @DeleteMapping("{id}")
    public void deleteAuthor(@PathVariable("id") Long id) {
        authorService.delete(id);
    }

}
