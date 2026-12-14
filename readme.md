# cerclebacon-api

Server Rest permettant de modifier les fichiers kbart.

## Installation
Ce projet utilise Maven, Java 21 et Spring Boot 4.

## Usage

Pour lancer le serveur en ligne de commande, exécuter :
```shell
mvn clean spring-boot:run -Dspring-boot.run.profiles=localhost
```

Il y a 10 variables d'environnement à configurer afin de faire tourner l'API correctement.
```shell
path.toLoad=

sudoc.auth.url=

# JWT Configuration
app.jwt.secret=
app.jwt.expirationInMs=3600000

spring.datasource.driverClassName=
spring.datasource.url=
spring.datasource.username=
spring.datasource.password=

spring.jpa.hibernate.ddl-auto=none
spring.jpa.show-sql=


```


Pour lancer les tests :
```shell
mvn test
```

## Contribution
Toutes contributions doit nécessairement passer par une Pull Request (PR) et doit être approuvé par un maintainer.