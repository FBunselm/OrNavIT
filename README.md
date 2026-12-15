# OrNavIT

OrNavIT is a Java 17 Swing application for database exploration and SQL execution.

## Architecture

- `app`: application startup and dependency composition
- `domain`: database-independent domain types
- `logic`: use cases and persistence ports
- `persistence`: JDBC repositories, dialects and SQL resources
- `ui`: Swing components, controllers and application window

Database operations run outside the Swing event-dispatch thread. UI components
depend on application services rather than JDBC implementations.

## Build and run

```shell
mvn clean verify
java -jar target/ornavit-1.0-SNAPSHOT.jar
```
