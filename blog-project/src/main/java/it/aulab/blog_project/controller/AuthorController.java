package it.aulab.blog_project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import it.aulab.blog_project.dtos.AuthorDto;
import it.aulab.blog_project.models.Author;
import it.aulab.blog_project.services.AuthorService;

@Controller
@RequestMapping("/authors")

public class AuthorController {

    @Autowired
    AuthorService authorService;

    @GetMapping
    public String index(Model viewModel) {
        viewModel.addAttribute("authors", authorService.readAll());
        viewModel.addAttribute("title", "Tutti gli autori");
        return "authors";
    }

    @GetMapping("create")
    public String createAuthorViews(Model viewModel) {
        viewModel.addAttribute("author", new Author());
        viewModel.addAttribute("title", "Crea un nuovo autore");
        return "createAuthor";
    }

    @PostMapping
    public String create(@ModelAttribute("author") Author author) {
        authorService.create(author);
        return "redirect:/authors";
    }

    @GetMapping("detail/{id}")
    public String detailAuthorViews(@PathVariable("id") Long id, Model viewModel) {
        AuthorDto author = authorService.read(id);
        viewModel.addAttribute("author", author);
        viewModel.addAttribute("title", "Dettaglio dell'autore " + author.getFirstname());
        return "detailAuthor";
    }

    @GetMapping("update/{id}")
    public String updateAuthorViews(@PathVariable("id") Long id, Model viewModel) {
        AuthorDto author = authorService.read(id);
        viewModel.addAttribute("author", author);
        viewModel.addAttribute("title", "Modifica l'autore " + author.getFirstname());
        return "updateAuthor";
    }

    @PostMapping("update")
    public String updateAuthor(@ModelAttribute("author") Author author) {
        authorService.update(author.getId(), author);
        return "redirect:/authors";
    }

    @GetMapping("delete/{id}")
    public String deleteAuthor(@PathVariable("id") Long id) {
        authorService.delete(id);
        return "redirect:/authors";
    }

}
