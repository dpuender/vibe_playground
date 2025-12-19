# Server Plan: Partner Management API

## Basis-Setup: OpenAPI Generator
Wir verwenden den OpenAPI Generator, um die API-Implementierung basierend auf der `partner_api.yaml` zu erstellen. Der Generator wird die Controller, DTOs und Schnittstellen für die Services automatisch generieren.

### Vorteile:
- Automatische Generierung von Boilerplate-Code (Controller, DTOs, etc.).
- Konsistenz zwischen der OpenAPI-Spezifikation und dem generierten Code.
- Spart Zeit bei der Implementierung.

### Nachteile:
- Generierter Code kann schwer zu warten sein.
- Anpassungen am generierten Code können bei erneuter Generierung überschrieben werden.

### Schritte:
1. Integration des OpenAPI Generator Maven Plugins in die `pom.xml`.
2. Platzierung der `partner_api.yaml` in `src/main/resources`.
3. Generierung des Codes mit dem Befehl:
   ```bash
   mvn openapi-generator:generate
   ```
4. Ergänzung der generierten Controller mit der Geschäftslogik.

---

## Zusätzliche Spring Plugins
### 1. **Spring Data JPA**
- **Wann sinnvoll:** Für die Interaktion mit der PostgreSQL-Datenbank.
- **Vorteile:** 
  - Reduziert Boilerplate-Code für Datenbankoperationen.
  - Unterstützt automatische Query-Generierung.
- **Nachteil:** Kann bei komplexen Abfragen weniger performant sein.

### 2. **Spring Security**
- **Wann sinnvoll:** Für Authentifizierung und Autorisierung der API.
- **Vorteile:**
  - Integrierte Unterstützung für OAuth2, JWT, und andere Authentifizierungsmechanismen.
  - Hohe Flexibilität bei der Konfiguration.
- **Nachteil:** Erfordert zusätzliche Konfiguration und erhöht die Komplexität.

### 3. **Spring Validation**
- **Wann sinnvoll:** Für die Validierung der API-Eingaben.
- **Vorteile:**
  - Unterstützt Annotationen wie `@NotNull`, `@Size`, etc.
  - Automatische Validierung von DTOs.
- **Nachteil:** Erfordert zusätzliche Konfiguration bei komplexen Validierungsregeln.

### 4. **Spring Boot Dev Tools**
- **Wann sinnvoll:** Für die Entwicklung, um Hot-Reload und schnellere Iterationen zu ermöglichen.
- **Vorteile:**
  - Automatisches Neuladen der Anwendung bei Code-Änderungen.
  - Verbessert die Entwicklungsproduktivität.
- **Nachteil:** Sollte in der Produktion deaktiviert werden.

### 5. **Lombok**
- **Wann sinnvoll:** Für die Reduzierung von Boilerplate-Code in Java-Klassen.
- **Vorteile:**
  - Generiert Getter, Setter, Konstruktoren und andere Methoden automatisch.
  - Verbessert die Lesbarkeit des Codes.
- **Nachteil:** Abhängigkeit von einer zusätzlichen Bibliothek.

### 6. **MapStruct**
- **Wann sinnvoll:** Für die automatische Konvertierung zwischen DTOs und Entitäten.
- **Vorteile:**
  - Generiert Mapper-Klassen zur Konvertierung zwischen Objekten.
  - Spart Zeit und reduziert Fehler bei der Implementierung von Mapping-Logik.
- **Nachteil:** Erfordert zusätzliche Konfiguration bei komplexen Mappings.

### 7. **Testcontainers**
- **Wann sinnvoll:** Für Integrationstests mit einer realen PostgreSQL-Datenbank.
- **Vorteile:**
  - Startet eine isolierte PostgreSQL-Datenbank in einem Docker-Container.
  - Liefert realistische Testbedingungen.
- **Nachteil:** Erfordert Docker auf dem Entwicklungssystem.

---

## Datenbankauswahl
### PostgreSQL
- **Warum:** Zuverlässige, relationale Datenbank mit Unterstützung für JSON-Daten.
- **Vorteile:**
  - Open Source und weit verbreitet.
  - Unterstützt komplexe Abfragen und JSON-Daten.
- **Nachteil:** Erfordert mehr Ressourcen als einfache Datenbanken.

---

## Unit-Tests und Integrationstests
- **Frameworks:** JUnit 5, Mockito.
- **Testumgebung:** Testcontainers für PostgreSQL.
- **Vorteile:**
  - Realistische Tests mit einer echten Datenbank.
  - Hohe Zuverlässigkeit der Tests.

---

## Empfehlung
- **Spring Plugins:** Spring Data JPA, Spring Security, Spring Validation, Spring Boot Dev Tools, Lombok, MapStruct.
- **Datenbank:** PostgreSQL.
- **Test-Setup:** Testcontainers für Integrationstests.