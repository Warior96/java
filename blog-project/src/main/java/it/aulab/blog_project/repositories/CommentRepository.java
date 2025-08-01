package it.aulab.blog_project.repositories;

import org.springframework.data.repository.ListCrudRepository;

import it.aulab.blog_project.models.Comment;

public interface CommentRepository extends ListCrudRepository<Comment, Long> {

}
