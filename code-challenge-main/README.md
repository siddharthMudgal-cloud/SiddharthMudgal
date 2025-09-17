# Retarus - Messages API

## Machine Set Up

For macOS:

expected to have `homebrew` installed.

use e.g. [jabba](https://github.com/Jabba-Team/jabba) to manage java versions installed on the machine

You might want to install the following tools:

- Maven
- Gradle
- Spring Boot

... and you might want to read the docs on these noteworthy dependencies:

- Spring Data JPA
- PostgreSQL

### Useful Commands

```sh
# Add Spring tap to Homebrew
brew tap spring-io/tap

# Install Spring Boot CLI
brew install spring-boot
```

After installation, you can verify it with:

```sh
spring --version
```


```sh
spring init --build=maven --java-version=17 \
  --dependencies=web,data-jpa,postgresql \
  --groupId=com.example --artifactId=messages-api \
  --name="Messages API" --package-name=com.retarus.messages \
  --description="API for messages" messages-api
```

... or using Gradle (this project uses Maven):

```sh
spring init --build=gradle --type=gradle-project --java-version=17 \
  --dependencies=web,data-jpa,postgresql \
  --groupId=com.example --artifactId=messages-api-gradle \
  --name="Messages API Gradle" --package-name=com.retarus.messages \
  --description="API for messages using Gradle" messages-api-gradle
```

### Project Structure


```sh
src/
├── main/
│   ├── java/         # Java source code
│   └── resources/    # Configuration files, static resources
└── test/
    ├── java/         # Test source code
    └── resources/    # Test configuration, resources
```


### Dependencies for our Messages API

- Spring Web: For RESTful API endpoints
- Spring Data JPA: ORM for database access (similar to ActiveRecord)
- PostgreSQL Driver: Database connectivity

## Building the app

```sh
./mvnw install
```

(or `mvn install` if you don't use the wrapper and have Maven installed globally)


## Detailed Structure

```
src/main/java/
└── com/example/messages/
    ├── controllers/        # REST endpoints
    │   └── MessageController.java
    ├── models/            # domain models
    │   └── Message.java
    └── services/          # business logic
        └── MessageService.java

src/main/resources/
├── application.properties
├── data.sql               # Database seed data
└── static/                # public files
    └── index.html
```


## Migrations

```sh
createdb messages_db
```

## To boot the app server

```sh
./mvnw spring-boot:run
```
