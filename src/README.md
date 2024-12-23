# GameProject

GameProject ist eine Spring-Boot-basierte Anwendung, die mit JavaFX kombiniert wird, um ein Vier-Gewinnt Spiel zu implementieren. Das Projekt demonstriert eine Client-Server-Architektur, die RESTful-APIs, tokenbasierte Benutzer-Authentifizierung und eine Connect-Four-Spiel-Engine integriert.

## Funktionen

- **Benutzerverwaltung**: Registrierung, Anmeldung und Abmeldung von Benutzern mit tokenbasierter Authentifizierung.
- **Spielfunktionalität**:
    - Neues Vier-Gewinnt Spiel starten.
    - Spielzüge für Spieler und KI durchführen.
    - Einfache und fortgeschrittene KI (zufällige Züge und Minimax-Algorithmus).
    - Gewinn- und Unentschieden-Erkennung für Vier gewinnt.
- **Server-Konfiguration**:
    - REST-APIs für Benutzer- und Spielverwaltung.
    - H2-In-Memory-Datenbank.
    - JSON Datenübertragung.
- **Frontend**: JavaFX Benutzeroberfläche.

## Voraussetzungen

- **Java 21**
- **Maven**

## Installation

1. Repository klonen:
   ```bash
   git clone https://gitlab.fhnw.ch/furkan.aydin/chatproject.git
   cd GameProject
   ```

2. Projekt mit Maven bauen:
   ```bash
   mvn clean install
   ```

3. Anwendung starten:
   ```bash
   mvn spring-boot:run
   ```

4. Auf die Server-APIs unter `http://localhost:50005` zugreifen.

5. Für das Frontend:
   ```bash
   java -jar target/GameProject-0.0.1-SNAPSHOT.jar
   ```

## Endpunkte

### Benutzer-Endpunkte
- **Benutzer registrieren**: `POST /users/register`
- **Benutzer anmelden**: `POST /users/login`
- **Benutzer abmelden**: `POST /users/logout`
- **Alle Benutzer auflisten** (nur Debugging): `GET /users`
- **Server-Ping**: `GET /ping`

### Spiel-Endpunkte
- **Neues Spiel starten**: `POST /game/new`
- **Einen Zug machen**: `POST /game/move`
- **Spiel beenden**: `POST /game/quit`
- **Alle Spiele auflisten** (nur Debugging): `GET /games`

## Architektur

### Backend
- **Framework**: Spring Boot
- **Datenbank**: H2 (In-Memory-Datenbank)
- **REST-APIs**: Für die Kommunikation zwischen Client und Server

### Frontend
- **Framework**: JavaFX
- **Struktur**: MVC (Model-View-Controller)
- **Funktionen**: Benutzerinteraktionen, Spielvisualisierung und Aktualisierung des Spielfelds

### Wichtige Klassen
- **ConnectFour.java**: Implementiert die Spiellogik, einschließlich Spieler- und KI-Zügen.
- **GameController.java**: Verwalten der REST-APIs für den Spiellebenszyklus.
- **UserController.java**: Verwaltung der Benutzerregistrierung, -anmeldung und -abmeldung.
- **ConnectFourClient.java**: JavaFX-Client für die Interaktion mit dem Spiel.
- **ConnectFourModel.java**: Stellt die Spieldaten dar und kommuniziert mit dem Backend.
- **ConnectFourView.java**: Definiert die UI-Komponenten des Spiels.

## Konfiguration

Die Anwendung wird in `application.properties` konfiguriert:

```properties
spring.application.name=GameProject
server.port=50005
spring.datasource.url=jdbc:h2:mem:AIGS
spring.datasource.password=asdf
spring.h2.console.enabled=true
```

## Abhängigkeiten

### Backend
- **Spring Boot Starter Data JPA**
- **Spring Boot Starter Web**
- **H2 Database**

### Frontend
- **JavaFX Controls**
- **JavaFX FXML**

### Test
- **Spring Boot Starter Test**


## Hinweis

Dieses README wurde mit Unterstützung von OpenAI ChatGPT erstellt.
