package it.aulab.blog_project.utils.mappings;

import org.modelmapper.PropertyMap;

import it.aulab.blog_project.dtos.AuthorDto;
import it.aulab.blog_project.models.Author;

public class AuthorToAuthorDtoPropertyMap extends PropertyMap<Author, AuthorDto> {

    @Override
    protected void configure() {
        using(new CollectionToIntegerConverter()).map(source.getPosts()).setPostsCount(null);
    }

}
