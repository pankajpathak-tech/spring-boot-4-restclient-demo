package com.example.rc_builder;

import org.apache.catalina.core.ApplicationContext;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestClient;

@SpringBootApplication
public class RcBuilderApplication {

	public static void main(String[] args) {
		SpringApplication.run(RcBuilderApplication.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(RestClient.Builder restClientBuilder) {
		return args -> {

			//RestClient restClient = RestClient.create("https://jsonplaceholder.typicode.com/");

			RestClient restClient = restClientBuilder
					.baseUrl("https://jsonplaceholder.typicode.com/").build();

			String body = restClient.get()
					.uri("/todos/1")
					.retrieve()
					.body(String.class);

			System.out.println(body);
		};
	}
}
