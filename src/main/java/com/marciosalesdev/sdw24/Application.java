package com.marciosalesdev.sdw24;

import com.marciosalesdev.sdw24.application.AskChampionsUseCase;
import com.marciosalesdev.sdw24.application.ListChampionsUseCase;
import com.marciosalesdev.sdw24.domain.ports.ChampionsRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}


	@Bean
	public ListChampionsUseCase providerListChampionsUserCase(ChampionsRepository repository) {
		return new ListChampionsUseCase(repository);
	}

	@Bean
	public AskChampionsUseCase providerAskChampionsUserCase(ChampionsRepository repository) {
		return new AskChampionsUseCase(repository);
	}
}
