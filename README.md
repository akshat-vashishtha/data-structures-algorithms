# Data Structures and Algorithms

A Java 21 Maven project for implementing and practicing data structures and algorithms.

## Project structure

```text
.
├── pom.xml
├── src
│   ├── main/java/com/example/dsa
│   │   └── Main.java
│   └── test/java/com/example/dsa
│       └── MainTest.java
└── README.md
```

## Requirements

- JDK 21 or newer
- Maven 3.9 or newer

## Build and test

```text
mvn test
```

## Run

```text
mvn compile exec:java -Dexec.mainClass=com.example.dsa.Main
```

Add new production code under `src/main/java/com/example/dsa` and corresponding tests under `src/test/java/com/example/dsa`.
