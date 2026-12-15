package com.ibtissam.clientms;

import com.ibtissam.clientms.entities.Client;
import com.ibtissam.clientms.repositories.ClientRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ClientMsApplication {

    public static void main(String[] args) {
        SpringApplication.run(ClientMsApplication.class, args);
    }

    @Bean
    CommandLineRunner init(ClientRepository clientRepository    ) {
        return args -> {
            Client cl1 = Client.builder()
                    .name("Logan")
                    .email("Logan@gmail.com")
                    .build();
            clientRepository.save(cl1);

            Client cl2 = Client.builder()
                    .name("Pujolle")
                    .email("Pyjolle@gmail.com")
                    .build();
            clientRepository.save(cl2);


        };
    }
}
