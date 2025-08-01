package it.aulab.blog_project.repositories;

import org.springframework.data.repository.ListCrudRepository;

import it.aulab.blog_project.models.Post;

public interface PostRepository extends ListCrudRepository<Post, Long> {

}
