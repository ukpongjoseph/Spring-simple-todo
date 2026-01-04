package dev.joseph.todo;

import java.util.Arrays;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class TodoApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext todoAppContext = SpringApplication.run(TodoApplication.class, args);
		Arrays.stream(todoAppContext.getBeanDefinitionNames()).forEach(System.out::println);
		
	}

}
