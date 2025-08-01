package it.aulab.blog_project;

import it.aulab.blog_project.models.Author;
import it.aulab.blog_project.models.Post;
import it.aulab.blog_project.repositories.AuthorRepository;
import it.aulab.blog_project.repositories.PostRepository;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase.Replace;
// import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.assertj.core.api.Assertions.*;

import java.util.List;

// @SpringBootTest
@DataJpaTest // per caricare e testare solo JPA
@AutoConfigureTestDatabase(replace = Replace.NONE) // per non inizializzare il database
class BlogProjectApplicationTests {

	// autowired per accedere ai metodi del repository
	@Autowired
	AuthorRepository authorRepository;

	@Autowired
	PostRepository postRepository;

	// dichiarazione variabile statica
	private static String domain;

	@BeforeAll
	static void beforeAll() {
		System.out.println("\n---- Prima di ogni test, una volta sola ----\n");
		domain = "@aulab.it";
	}

	@BeforeEach // prima di ogni test
	void load() { // caricare dati di test in db
		System.out.println("Caricamento dati di test in db");
		Author a1 = new Author();
		a1.setFirstname("Giuseppe");
		a1.setLastname("Verdi");
		a1.setEmail("g" + domain);
		authorRepository.save(a1);

		Author a2 = new Author();
		a2.setFirstname("Franco");
		a2.setLastname("Taralli");
		a2.setEmail("f@t.com");
		authorRepository.save(a2);

		Author a3 = new Author();
		a3.setFirstname("Luigi");
		a3.setLastname("Olive");
		a3.setEmail("l@o.com");
		authorRepository.save(a3);

		Post p1 = new Post();
		p1.setTitle("Primo post");
		p1.setBody("Questo è il primo post");
		p1.setPublish_date("20240131");
		p1.setAuthor(a1);
		postRepository.save(p1);

		Post p2 = new Post();
		p2.setTitle("Secondo post");
		p2.setBody("Questo è il secondo post");
		p2.setPublish_date("20250228");
		p2.setAuthor(a1);
		postRepository.save(p2);

		Post p3 = new Post();
		p3.setTitle("Terzo post");
		p3.setBody("Questo è il terzo post");
		p3.setPublish_date("20250522");
		p3.setAuthor(a3);
		postRepository.save(p3);

	}

	// @Test
	// void contextLoads() {
	// }

	// eseguire test con play, provetta testing o in terminale con ./mvnw test
	// derived query con un parametro
	@Test
	void findByFirstname() {
		System.out.println("Test su derived query findByFirstname un parametro");
		assertThat(authorRepository.findByFirstname("Giuseppe"))
				.extracting("firstname")
				.containsOnly("Giuseppe");
		System.out.println("------- ESITO POSITIVO -------\n");
	}

	// derived query con due parametri
	@Test
	void findByLastnameAndEmail() {
		System.out.println("Test su derived query findByLastnameAndEmail due parametri");
		List<Author> resultLastnameAndEmail = authorRepository.findByLastnameAndEmail("Verdi", "g" + domain);
		assertThat(resultLastnameAndEmail)
				.extracting("lastname")
				.containsOnly("Verdi");
		assertThat(resultLastnameAndEmail)
				.extracting("email")
				.containsOnly("g" + domain);
		System.out.println("------- ESITO POSITIVO -------\n");
	}

	// native query SQL con parametro fissato
	@Test
	void findByFirstnameNativeSQL() {
		System.out.println("Test su native query SQL con parametro fissato findByFirstnameNativeSQL");
		assertThat(authorRepository.findByFirstnameNativeSQL("Giuseppe"))
				.isNotEmpty()
				.extracting("firstname")
				.containsOnly("Giuseppe");
		System.out.println("------- ESITO POSITIVO -------\n");
	}

	// native query SQL con parametro dinamico
	@Test
	void findByFirstnameNativeSQLParam() {
		System.out.println("Test su native query SQL con parametro dinamico findByFirstnameNativeSQLParam");
		assertThat(authorRepository.findByFirstnameNativeSQLParam("Giuseppe"))
				.extracting("firstname")
				.containsOnly("Giuseppe");
		System.out.println("------- ESITO POSITIVO -------\n");
	}

	// not native query JPQL con parametro fissato
	@Test
	void findByFirstnameNotNativeJPQL() {
		System.out.println("Test su not native query JPQL con parametro fissato findByFirstnameNotNativeJPQL");
		assertThat(authorRepository.findByFirstnameNotNativeJPQL("Giuseppe"))
				.extracting("firstname")
				.containsOnly("Giuseppe");
		System.out.println("------- ESITO POSITIVO -------\n");
	}

	// not native query JPQL con parametro dinamico
	@Test
	void findByFirstnameNotNativeJPQLParam() {
		System.out.println("Test su not native query JPQL con parametro dinamico findByFirstnameNotNativeJPQLParam");
		assertThat(authorRepository.findByFirstnameNotNativeJPQLParam("Giuseppe"))
				.extracting("firstname")
				.containsOnly("Giuseppe");
		System.out.println("------- ESITO POSITIVO -------\n");
	}

	// test su numero di autori
	@Test
	void countAuthors() {
		System.out.println("Test su countAuthors");
		assertThat(authorRepository.count())
				.isEqualTo(3);
		System.out.println("------- ESITO POSITIVO -------\n");
	}

	// test su relazione authors posts
	@Test
	void checkAuthor() {
		System.out.println("Test su relazione authors posts");
		assertThat(postRepository.findAll()) // recupera tutti i post
				.extracting("author") // estrae l'autore di ogni post
				.extracting("firstname") // estrae il nome dell'autore di ogni post
				.containsOnly("Giuseppe", "Luigi");
		System.out.println("------- ESITO POSITIVO -------\n");
	}

	// cancellazione
	@Test
	void deletePost() {
		System.out.println("Test su cancellazione");
		Iterable<Post> posts = postRepository.findAll();
		Post p = posts.iterator().next();
		postRepository.delete(p);
		assertThat(postRepository.findAll())
				.hasSize(2);
		System.out.println("------- ESITO POSITIVO -------\n");
	}

	// update
	@Test
	void updatePost() {
		System.out.println("Test su update");
		Iterable<Post> posts = postRepository.findAll();
		Post p = posts.iterator().next();
		p.setTitle("Nuovo titolo modificato");
		postRepository.save(p);
		assertThat(postRepository.findById(p.getId()))
				.get()
				.extracting("title")
				.isEqualTo("Nuovo titolo modificato");
		System.out.println("------- ESITO POSITIVO -------\n");
	}

}
