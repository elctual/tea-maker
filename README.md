# Tea Maker

A small Java Swing simulator of a tea machine, built to practise design patterns. You fill the machine, make tea or boil water, and every finished batch is logged to MySQL. Once the daily total reaches 10 cups, the app shows a health warning.

Built by **Elif Andibay** for *SE 3317 Software Design and Architecture* at Yaşar University (Fall 2025).

<p align="center">
  <img src="docs/screenshot.png" alt="Tea Maker in the DONE state, showing the health warning" width="640">
</p>

## Design patterns

| Pattern | Where | Why |
| --- | --- | --- |
| **MVC** | `MVC/` | Separates the Swing window, the user actions and the machine logic |
| **State** | `StatePat/` | Each machine state decides which actions it allows and what comes next |
| **Observer** | `Observer/` | The view updates itself whenever the model changes state |
| **Decorator** | `Decorator/` | Adds the health warning to the status message without changing the basic message |

### Machine states

```mermaid
stateDiagram-v2
    [*] --> EMPTY
    EMPTY --> IDLE: fill
    IDLE --> MAKING_TEA: start
    IDLE --> BOILING_WATER: boil
    MAKING_TEA --> DONE: 2 s timer
    BOILING_WATER --> DONE: 2 s timer
    DONE --> EMPTY: reset
```

## Getting started

**Requirements:** JDK 17 or newer, Maven, MySQL 8.

1. Create the database:
   ```bash
   mysql -u root -p < database/schema.sql
   ```
2. Copy `db.properties.example` to `db.properties` and fill in your MySQL user and password.
3. Run the app:
   ```bash
   mvn compile exec:java
   ```

Run the tests with `mvn test`. They cover the state transitions and the decorator, and need no database.

## Tech stack

Java 17 · Swing · JDBC · MySQL 8 · Maven · JUnit 5
