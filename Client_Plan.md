# Client Plan: Svelte-Anwendung für das Partner Management

## 1. Zieldefinition

### Hauptzweck
Entwicklung eines modernen, eleganten und reaktionsschnellen Svelte-Clients zur Verwaltung von Partnern und Rollen. Die Anwendung dient als Frontend (Consumer) für die bereitgestellte Partner Management API.

### Nutzergruppen
- **PartnerManager:** Hauptnutzer, der Partner und deren Rollen anlegt, bearbeitet und verwaltet.
- **Admin:** Hat vollen Zugriff und kann alle Daten einsehen und modifizieren.
- **Viewer:** Kann Partner- und Rollendaten nur einsehen.

### Kernfunktionen
- Auflisten, Erstellen, Anzeigen, Bearbeiten und Löschen von Partnern.
- Auflisten, Erstellen, Anzeigen, Bearbeiten und Löschen von Rollen.
- Zuweisen von Rollen zu Partnern und Entfernen dieser Zuweisungen.
- Benutzerfreundliche Formulare mit Validierung.
- Authentifizierung und autorisierungsbasiertes Anzeigen von UI-Elementen.

---

## 2. Technologie-Stack und Architektur

Um eine professionelle und wartbare Codebasis zu gewährleisten, wird folgender Technologie-Stack empfohlen:

### Framework & Build-Tool
- **SvelteKit:** Als Full-Stack-Framework für Svelte. Es bietet dateibasiertes Routing, Server-Side Rendering (SSR) und eine optimierte Build-Pipeline, was zu einer exzellenten Performance führt.
- **Vite:** Das zugrundeliegende Build-Tool, das für eine extrem schnelle Entwicklungsumgebung sorgt.

### Sprache
- **TypeScript:** Für durchgängige Typsicherheit von der API bis zum UI-Component. Dies reduziert Fehler und verbessert die Entwicklererfahrung (Developer Experience).

### API-Client
- **OpenAPI-Codegen (z.B. `openapi-typescript-codegen`):** Automatische Generierung eines typsicheren TypeScript-API-Clients direkt aus der `partner_api.yaml`.
  - **Vorteil:** Der Client ist immer synchron mit der API-Spezifikation. Änderungen an der API führen zu Compile-Time-Fehlern im Client, falls Anpassungen nötig sind.

### Datenabruf & State Management
- **TanStack Query for Svelte (Svelte Query):** Eine leistungsstarke Bibliothek für das Management von Server-Zuständen.
  - **Vorteile:**
    - Vereinfacht das Abrufen, Cachen, Synchronisieren und Aktualisieren von Server-Daten.
    - Automatische Verwaltung von Lade- (Loading) und Fehlerzuständen (Error States).
    - Reduziert Boilerplate-Code erheblich.

### Styling & UI-Komponenten
- **Tailwind CSS:** Ein Utility-First-CSS-Framework für schnelles und konsistentes Design moderner Oberflächen.
- **Shadcn-Svelte:** Eine Sammlung von wiederverwendbaren UI-Komponenten (wie Buttons, Formulare, Tabellen, Dialoge), die auf Tailwind CSS aufbauen.
  - **Vorteil:** Bietet eine hervorragende Grundlage für ein elegantes und "headless" UI, das vollständig anpassbar ist.

### Formular-Management
- **Svelte-Forms-Lib oder Felte:** Bibliotheken zur Vereinfachung der Formularerstellung, -validierung und -zustandsverwaltung.

### Testing
- **Vitest:** Für schnelle Unit- und Component-Tests in einer Vite-Umgebung.
- **Playwright:** Für robuste End-to-End (E2E)-Tests, die das Nutzerverhalten im Browser simulieren.

---

## 3. Projektstruktur

Eine klare und skalierbare Ordnerstruktur ist entscheidend. Die SvelteKit-Standardstruktur wird wie folgt erweitert:

```
/
├── src/
│   ├── lib/
│   │   ├── api/
│   │   │   ├── generated/      # Auto-generierter API-Client
│   │   │   └── index.ts        # Konfiguration und Export des API-Clients
│   │   ├── components/
│   │   │   ├── layout/         # Layout-Komponenten (Header, Sidebar, etc.)
│   │   │   ├── ui/             # Basis-UI-Komponenten (von Shadcn-Svelte)
│   │   │   └── partners/       # Partner-spezifische Komponenten (z.B. PartnerTable, PartnerForm)
│   │   │   └── roles/          # Rollen-spezifische Komponenten
│   │   ├── stores/             # Globale Svelte Stores (z.B. für User-Session)
│   │   └── utils/              # Hilfsfunktionen (z.B. Datumsformatierung)
│   │
│   ├── routes/
│   │   ├── +layout.svelte      # Hauptlayout der Anwendung
│   │   ├── +page.svelte        # Startseite (z.B. Dashboard)
│   │   │
│   │   ├── partners/
│   │   │   ├── +page.svelte      # Liste aller Partner (Tabelle)
│   │   │   ├── new/
│   │   │   │   └── +page.svelte  # Formular zum Erstellen eines neuen Partners
│   │   │   └── [id]/
│   │   │       ├── +page.svelte  # Detailansicht eines Partners
│   │   │       └── edit/
│   │   │           └── +page.svelte # Formular zum Bearbeiten eines Partners
│   │   │
│   │   └── roles/              # Struktur analog zu /partners
│   │       └── ...
│   │
│   └── app.d.ts                # Globale Typdefinitionen für SvelteKit
│
├── static/                     # Statische Dateien (Favicon, etc.)
└── tests/                      # Playwright E2E-Tests
```

---

## 4. Implementierungsschritte

1.  **Setup des SvelteKit-Projekts:**
    - Initialisierung eines neuen SvelteKit-Projekts mit TypeScript- und Tailwind-CSS-Unterstützung.
    - `npm create svelte@latest my-app`

2.  **API-Client generieren:**
    - Integration des OpenAPI-Codegen-Tools in das Projekt.
    - Konfiguration eines NPM-Skripts (z.B. `npm run generate:api`), das den Client aus der `partner_api.yaml` generiert und in `src/lib/api/generated` ablegt.

3.  **Authentifizierung:**
    - Implementierung eines Login-Flows (z.B. auf einer `/login`-Route).
    - Speicherung des Authentifizierungs-Tokens (z.B. JWT) in einem sicheren `httpOnly` Cookie über einen SvelteKit-Server-Hook.
    - Der API-Client wird so konfiguriert, dass er das Token bei jeder Anfrage mitsendet.

4.  **Layout und Routing:**
    - Erstellung des Hauptlayouts (`src/routes/+layout.svelte`) mit Navigation (z.B. Sidebar).
    - Implementierung von "Protected Routes" mithilfe von SvelteKit-Layouts, die prüfen, ob ein Nutzer authentifiziert ist.

5.  **Feature-Implementierung: Partner-Verwaltung:**
    - **Partner-Liste (`/partners`):**
      - Erstellung einer Svelte-Seite, die `useQuery` von Svelte Query nutzt, um `listPartners` aufzurufen.
      - Darstellung der Daten in einer Tabelle (`PartnerTable`-Komponente) mit Lade- und Fehlerzuständen.
    - **Partner erstellen/bearbeiten (`/partners/new`, `/partners/[id]/edit`):**
      - Erstellung einer wiederverwendbaren `PartnerForm`-Komponente.
      - Nutzung von `useMutation` (Svelte Query) für die `createPartner`- und `updatePartner`-Operationen.
      - Implementierung der Formularvalidierung.

6.  **Feature-Implementierung: Rollen-Verwaltung:**
    - Umsetzung analog zur Partner-Verwaltung für die Rollen-Endpunkte.

7.  **Feature-Implementierung: Rollen-Zuweisung:**
    - In der Partner-Detailansicht (`/partners/[id]`) wird eine Komponente zur Verwaltung der Rollen des Partners integriert.
    - Diese Komponente nutzt die (noch zu definierenden) Endpunkte wie `GET /partners/{id}/roles` und `POST /partners/{id}/roles`.

8.  **Testing:**
    - Schreiben von Unit-Tests für kritische Hilfsfunktionen und Komponenten-Logik mit Vitest.
    - Erstellung von E2E-Tests mit Playwright für die Haupt-User-Flows (Login, Partner erstellen, Partner bearbeiten, Partner löschen).

---

## 5. Nächste Schritte

- **API-Erweiterung:** Die `partner_api.yaml` muss um die Endpunkte für die Partner-Rollen-Zuordnung erweitert werden, wie in `API_Plan.md` beschrieben.
- **UI-Design:** Erstellung von Mockups oder Wireframes, um das Design der Benutzeroberfläche vor der Implementierung zu visualisieren.
- **Projekt-Initialisierung:** Starten des SvelteKit-Projekts gemäß den oben genannten Schritten.