package com.new_project.journal_entry;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.mongodb.MongoDatabaseFactory;
import org.springframework.data.mongodb.MongoTransactionManager;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.web.client.RestTemplate;

@EnableTransactionManagement
@SpringBootApplication
public class JournalEntryApplication {
	public static void main(String[] args) {
		SpringApplication.run(JournalEntryApplication.class, args);
	}

	@Bean
	public PlatformTransactionManager falana(MongoDatabaseFactory bdFactory) {
		return new MongoTransactionManager(bdFactory);
	}

	@Bean
	public RestTemplate restTemplate() {
		return new RestTemplate();
	}

}
