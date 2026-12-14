package fr.abes.cerclebaconapi.config;

import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.URL;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@ConfigurationProperties(prefix = "sudoc.auth")
@Validated
public record AuthenticationProperties(@NotBlank @URL String url) {}