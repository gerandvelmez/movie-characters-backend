package com.fonyou.characters;

import com.fonyou.characters.util.ImageProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(ImageProperties.class)
public class MovieCharactersApplication {

	public static void main(String[] args) {
		SpringApplication.run(MovieCharactersApplication.class, args);
	}
}
