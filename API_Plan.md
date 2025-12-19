## 1. Zieldefinition

### Hauptzweck
Die Schnittstelle dient als Grundlage für die Implementierung eines Spring Boot Servers (Provider) und eines Svelte Clients (Consumer).

### Nutzer
- **Interne Entwickler:** Für die Entwicklung und Wartung des Systems.
- **Externe Partner:** Für die Nutzung der API zur Integration in ihre Systeme.

### Sicherheitsanforderungen
- Die Schnittstelle soll nur für authentifizierte und autorisierte Nutzer zugänglich sein.
- Authentifizierung und Autorisierung sind Pflicht.

---

## 2. Ressourcen und Endpunkte

### Ressourcen
- **Partner:** Verwaltung von Partnern, die mehrere Rollen zugeordnet bekommen können.
- **Rollen:** Verwaltung von Rollen, die Partnern zugewiesen werden können.

### Endpunkte
#### Partner
- `POST /partners` – Partner anlegen.
- `GET /partners` – Liste aller Partner abrufen.
- `GET /partners/{id}` – Details eines Partners abrufen.
- `PUT /partners/{id}` – Partnerdaten vollständig aktualisieren.
- `PATCH /partners/{id}` – Partnerdaten teilweise aktualisieren.
- `DELETE /partners/{id}` – Partner löschen.

#### Rollen
- `POST /roles` – Rolle anlegen.
- `GET /roles` – Liste aller Rollen abrufen.
- `GET /roles/{id}` – Details einer Rolle abrufen.
- `PUT /roles/{id}` – Rollendaten vollständig aktualisieren.
- `PATCH /roles/{id}` – Rollendaten teilweise aktualisieren.
- `DELETE /roles/{id}` – Rolle löschen.

#### Partner-Rollen-Zuordnung
- `POST /partners/{id}/roles` – Rolle zu einem Partner hinzufügen.
- `GET /partners/{id}/roles` – Rollen eines Partners abrufen.
- `DELETE /partners/{id}/roles/{roleId}` – Rolle von einem Partner entfernen.

### Abhängigkeiten
- Ein Partner kann mehrere Rollen haben.
- Eine Rolle kann mehreren Partnern zugeordnet werden.

---

## 3. Datenmodell

### Partner
- **Felder:** 
  - `id`: Eindeutige Identifikation des Partners.
  - `name`: Name des Partners.
  - `email`: E-Mail-Adresse.
  - `phone`: Telefonnummer.
  - `address`: Adresse des Partners.
  - `createdAt`: Erstellungsdatum.
  - `updatedAt`: Letzte Aktualisierung.

- **Validierung:** 
  - Pflichtfelder: `name`, `email`.
  - E-Mail-Format: Muss gültig sein.
  - Telefonnummer-Format: Optional, aber wenn vorhanden, muss es gültig sein.

### Rolle
- **Felder:** 
  - `id`: Eindeutige Identifikation der Rolle.
  - `name`: Name der Rolle.
  - `description`: Beschreibung der Rolle, um ihre Bedeutung klarzustellen.

- **Validierung:** 
  - Pflichtfelder: `name`, `description`.
  - Name muss eindeutig sein.

---

## 4. Authentifizierung und Autorisierung

### Authentifizierungsmethoden
- **OAuth2:** Verwendung von JWT (JSON Web Tokens) für die Authentifizierung und Sitzungsverwaltung.
- **API-Schlüssel:** Für externe Partner, die keinen OAuth2-Flow implementieren können, soll die Nutzung eines API-Schlüssels möglich sein.

### Autorisierung
- **Rollenbasierte Zugriffskontrolle (RBAC):** Die Zugriffsrechte basieren auf den Rollen der Nutzer.
- **Zugriffsberechtigungen:**
  - **Admin:** Vollzugriff auf alle Ressourcen (lesen, schreiben, löschen).
  - **PartnerManager:** Zugriff auf Partner- und Rollenverwaltung (lesen, schreiben).
  - **Viewer:** Nur Lesezugriff auf die Ressourcen.

---

## 5. Fehlerbehandlung

### Fehlercodes
- `400 Bad Request` – Ungültige Anfrage.
- `401 Unauthorized` – Nicht authentifiziert.
- `403 Forbidden` – Keine Berechtigung.
- `404 Not Found` – Ressource nicht gefunden.
- `500 Internal Server Error` – Serverfehler.

### Fehlermeldungsformat
- Die Fehlermeldungen sollen im JSON-Format zurückgegeben werden und folgende Struktur haben:
```json
{
  "error": "InvalidRequest",
  "message": "The provided data is invalid.",
  "details": []
}
```

---

## 6. Dokumentation

### Tools
- **Swagger Editor:** Wird für die Erstellung der OpenAPI-Spezifikation verwendet.
- **SwaggerDoc Plugin für Spring Boot:** Die API-Dokumentation wird über den Spring Boot Server bereitgestellt.

### Interaktivität
- Die Dokumentation soll interaktiv sein und eine Try-it-out-Funktion bieten.

---

## 7. Tests und Validierung

### Validierung
- **OpenAPI-Linter:** Wird verwendet, um die Korrektheit der OpenAPI-Spezifikation sicherzustellen.

### Tests
- **UseBruno:** Automatisierte Tests werden mit UseBruno durchgeführt, um die Funktionalität der API zu prüfen.

---

## 8. Deployment und Versionierung

### Versionierung
- Die API wird in der URL versioniert, z. B. `/v1/partners`, `/v2/roles`.

### Kompatibilität
- Ältere Versionen der API sollen weiterhin unterstützt werden, um Abwärtskompatibilität für externe Partner zu gewährleisten.

### Erweiterbarkeit
- Die API soll so gestaltet werden, dass zukünftige Erweiterungen einfach integriert werden können.