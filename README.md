# aiml3d: Spring Boot mail demo (IoC, DI, Profiles)

A small Spring Boot app that "sends" mail through an interface. Spring picks the provider by profile:

| Profile | Bean used        |
|---------|------------------|
| `dev`   | `GmailSender`    |
| `prod`  | `ZohoMailSender` |

## Requirements
- **JDK 21 or newer** (check with `java -version`). JDK 17 or older will not build this project.
- No Maven install needed: use the included `mvnw` wrapper.

## Run
```bash
./mvnw spring-boot:run          # macOS / Linux
mvnw.cmd spring-boot:run        # Windows
```
The app starts on port **8082** with the `dev` profile.

## Try it (Postman or curl)
```bash
curl -X POST "http://localhost:8082/mail/send?to=ravi@example.com&subject=Hi&body=Hello"
```
The console prints `... sent using gmail`.

## Switch to Zoho without changing code
Set `spring.profiles.active=prod` in `src/main/resources/application.properties`, or run:
```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=prod
```
