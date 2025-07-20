package org.jws.jwsboard;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class JWSboardApplication {

    public static void main(String[] args) {
        SpringApplication.run(JWSboardApplication.class, args);
    }

}
