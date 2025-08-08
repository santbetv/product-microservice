# msproduct – Cómo ejecutar

## Requisitos

- Java 17 (probado con Temurin/Zulu 17)
- Maven 3.8+
- Puerto libre **8089**

## Compilar y correr

### Opción A: con Maven

```bash
mvn clean install
mvn clean spring-boot:run
```

### Opción B: JAR ejecutable

```bash
mvn clean install
mvn clean package -DskipTests
java -jar target/msproduct-*.jar
```

