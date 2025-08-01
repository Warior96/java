package it.aulab.blog_project.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
// import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.data.repository.query.Param;

import it.aulab.blog_project.models.Author;

public interface AuthorRepository extends ListCrudRepository<Author, Long> {

    // derived query
    List<Author> findByFirstname(String firstname);
    // SELECT * FROM authors WHERE firstname = value

    List<Author> findByLastnameAndEmail(String lastname, String email);
    // SELECT * FROM authors WHERE lastname = value1 AND email = value2

    // native query SQL
    // parametro fissato (hardcoded)
    @Query(value = "SELECT * FROM authors a WHERE a.firstname = 'Giuseppe'", nativeQuery = true)
    List<Author> findByFirstnameNativeSQL(String firstname);
    // SELECT * FROM authors a WHERE a.firstname = 'Giuseppe'

    // parametro dinamico
    @Query(value = "SELECT * FROM authors a WHERE a.firstname = :firstnameparam", nativeQuery = true)
    List<Author> findByFirstnameNativeSQLParam(@Param("firstnameparam") String firstname);
    // SELECT * FROM authors a WHERE a.firstname = value

    // not native query JPQL
    // parametro fissato
    @Query("SELECT a FROM Author a WHERE a.firstname = 'Giuseppe'")
    List<Author> findByFirstnameNotNativeJPQL(String firstname);
    // SELECT * FROM authors a WHERE a.firstname = 'Giuseppe'

    // parametro dinamico
    @Query("SELECT a FROM Author a WHERE a.firstname = :firstnameparam")
    List<Author> findByFirstnameNotNativeJPQLParam(@Param("firstnameparam") String firstname);
    // SELECT * FROM authors a WHERE a.firstname = value

}
