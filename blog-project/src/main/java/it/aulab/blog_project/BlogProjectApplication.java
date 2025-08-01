package it.aulab.blog_project;

import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import it.aulab.blog_project.utils.mappings.AuthorToAuthorDtoPropertyMap;

@SpringBootApplication
public class BlogProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(BlogProjectApplication.class, args);
	}

	// handler per istanziare obj modelMapper che fa mapping
	@Bean
	public ModelMapper instanceModelMapper() {
		ModelMapper mapper = new ModelMapper();
		// inserire eventuali configurazioni di model mapper per gestire mapping
		mapper.addMappings(new AuthorToAuthorDtoPropertyMap());
		return mapper;
	}

}
