package fr.abes.cerclebaconapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class CercleBaconApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(CercleBaconApiApplication.class, args);
    }

}
