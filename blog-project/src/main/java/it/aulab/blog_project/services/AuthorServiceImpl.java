package it.aulab.blog_project.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import it.aulab.blog_project.dtos.AuthorDto;
import it.aulab.blog_project.models.Author;
import it.aulab.blog_project.models.Post;
import it.aulab.blog_project.repositories.AuthorRepository;

@Service

public class AuthorServiceImpl implements AuthorService {

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private ModelMapper mapper;

    @Override
    public List<AuthorDto> readAll() {
        List<AuthorDto> dtos = new ArrayList<AuthorDto>();
        for (Author author : authorRepository.findAll()) {
            dtos.add(mapper.map(author, AuthorDto.class));
        }
        return dtos;
    }

    @Override
    public AuthorDto read(Long id) {
        Optional<Author> optAuthor = authorRepository.findById(id);
        if (optAuthor.isPresent()) {
            return mapper.map(optAuthor.get(), AuthorDto.class);
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Author id " + id + " not found");
        }
    }

    @Override
    public List<AuthorDto> read(String firstname) {
        if (firstname == null)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        List<AuthorDto> dtos = new ArrayList<AuthorDto>();
        for (Author author : authorRepository.findByFirstname(firstname)) {
            dtos.add(mapper.map(author, AuthorDto.class));
        }
        return dtos;
    }

    @Override
    public List<AuthorDto> read(String lastname, String email) {
        if (lastname == null || email == null)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        List<AuthorDto> dtos = new ArrayList<AuthorDto>();
        for (Author author : authorRepository.findByLastnameAndEmail(lastname, email)) {
            dtos.add(mapper.map(author, AuthorDto.class));
        }
        return dtos;
    }

    @Override
    public AuthorDto create(Author author) {
        if (author.getEmail() == null)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        return mapper.map(authorRepository.save(author), AuthorDto.class);
    }

    @Override
    public AuthorDto update(Long id, Author author) {
        if (authorRepository.existsById(id)) {
            author.setId(id);
            return mapper.map(authorRepository.save(author), AuthorDto.class);
        } else {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);

        }
    }

    @Override
    public void delete(Long id) {
        if (authorRepository.existsById(id)) {
            Author author = authorRepository.findById(id).get();
            List<Post> authorPosts = author.getPosts();
            for (Post post : authorPosts) {
                post.setAuthor(null);
            }
            authorRepository.deleteById(id);
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Author id " + id + " not found");
        }
    }

}
