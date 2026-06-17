package org.java.jdbc.security.apporders;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication
@EnableKafka
public class AppOrdersApplication {

    public static void main(String[] args) {
        SpringApplication.run(AppOrdersApplication.class, args);
    }

}
