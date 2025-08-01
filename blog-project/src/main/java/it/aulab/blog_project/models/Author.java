// POJO => Plain Old Java Object
package it.aulab.blog_project.models;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity // dichiarazione entità
@Table(name = "authors") // dichiarazione tabella
public class Author {

    @Id // dichiarazione chiave primaria PK
    @GeneratedValue(strategy = GenerationType.IDENTITY) // autoincrement
    private Long id; // BIGINT => Long

    @Column(name = "firstname", nullable = true, length = 100)
    private String firstname;

    @Column(name = "lastname", nullable = true, length = 100)
    private String lastname;

    @Column(unique = true, nullable = false, length = 100)
    private String email;

    // relazione con posts
    @OneToMany(mappedBy = "author") // un autore può avere molti post
    // ignorare la relazione con post nel json per evitare loop
    @JsonIgnoreProperties("author")
    private List<Post> posts = new ArrayList<Post>(); // lista di post
    // default arraylist per evitare nullpointer exception

    // costruttore vuoto poichè è un POJO
    public Author() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Post> getPosts() {
        return posts;
    }

    public void setPosts(List<Post> posts) {
        this.posts = posts;
    }

}
