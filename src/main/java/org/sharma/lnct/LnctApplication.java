package org.sharma.lnct;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class LnctApplication {

    public static void main(String[] args) {
        SpringApplication.run(LnctApplication.class, args);
    }

}
