package com.PNaredi.Content_Calendar;

import com.PNaredi.Content_Calendar.config.ContentCalendarProperties;
import com.PNaredi.Content_Calendar.model.Content;
import com.PNaredi.Content_Calendar.model.Status;
import com.PNaredi.Content_Calendar.model.Type;
import com.PNaredi.Content_Calendar.repository.ContentRepository;
import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;

import java.time.LocalDateTime;
import java.util.Arrays;

@EnableConfigurationProperties(ContentCalendarProperties.class)
@SpringBootApplication
public class Application {

	public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
//		ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);
//        Arrays.stream(context.getBeanDefinitionNames()).forEach(System.out::println);
	}
    /*
    @Bean
    CommandLineRunner commandLineRunner(ContentRepository repository) {
        return args -> {
            // insert data into spring data jdbc
            Content content = new Content(
                    null,
                    "Spring Data",
                    "Spring Data with JDBC",
                    Status.IDEA,
                    Type.ARTICLE,
                    LocalDateTime.now(),
                    null,
                    ""

            );
            repository.save(content);
        };
    }
    */

}


