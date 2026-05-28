# Leistungsnachweis: Patient Vital Signs Dashboard

**Bearbeitungsdauer:** 60 Minuten

---

## 📋 Szenario

Du arbeitest als Junior Fullstack-Developer für ClinicPlus© im Entwicklungsteam für das "VitalWatch"-Modul - ein System zur Überwachung von Patienten-Vitalzeichen (Herzfrequenz, Blutdruck, Sauerstoffsättigung, Temperatur). Das Team hat schnell einen Prototyp gebaut, aber es gibt **Bugs und unvollständige Features**.

Es gibt ein Frontend (React + Quinoa) und ein Backend (Quarkus) mit einer Datenbank (H2 - in-Memory).

---

## User Stories

### Story 1: Vitalwert erfassen

Als Pflegekraft möchte ich neue Vitalzeichen-Messungen über das API speichern können.

**Anforderung:**

- Valide Daten → 201 Created + Vitalzeichen mit ID zurück
- Invalid Daten → **400 Bad Request** (nicht 500!)

**Akzeptanzkriterien:**

- ✓ Vitalzeichen speichern funktioniert
- ✓ Fehlende Felder (type, value) werden abgelehnt
- ✓ Ungültige Werte werden abgelehnt (negativ, außerhalb physiologischer Range)
- ✓ HR muss zwischen 40-200 bpm sein
- ✓ O2SAT muss zwischen 0-100% sein
- ✓ Integration Tests schreiben (mindestens 4 Test Cases)

---

### Story 2: Aktuelle Vitalzeichen anzeigen

Als Arzt möchte ich die letzten Vitalzeichen eines Patienten sehen und nach Typ filtern können.

**Definition: Aktuell**

- Zeige die letzten 24 Stunden an (sortiert nach Timestamp DESC)
- Filtermöglichkeit nach Typ (HR, BP, O2SAT, TEMP)

**Akzeptanzkriterien:**

- ✓ API liefert Vitalzeichen der letzten 24h
- ✓ Frontend zeigt Tabelle mit Typ, Wert, Zeitstempel
- ✓ Type-Filter funktioniert
- ✓ Error Handling, wenn API ausfällt
- ✓ Tests schreiben (mindestens 3 Test Cases)

---

### Story 3: Alert-Schwellenwerte validieren

Implementiere einen **Custom Validator** für Vitalzeichen basierend auf konfigurierbaren Schwellen.

**Anforderung:**

- Wenn Vitalzeichen außerhalb des Schwellenwerts liegt → Alert wird erstellt
- HR: 40-120 bpm (Warnung bei > 120, kritisch bei < 40)
- O2SAT: 90-100% (kritisch bei < 90)
- TEMP: 36.5-37.5°C (Warnung bei > 37.5, kritisch bei < 36.5)

**Test Cases:**

- ✓ HR 130 → WARNING Alert
- ✓ HR 35 → CRITICAL Alert
- ✓ O2SAT 85 → CRITICAL Alert
- ✓ TEMP 38.5 → WARNING Alert
- ✓ Normaler Wert → kein Alert

---

## 🐛 Bug Reports

### Bug 1: POST mit ungültiger Dosierung gibt 500 statt 400

**Beobachtung:**

```
POST /api/patients/1/vitals
{
  "type": "HR",
  "value": -50,
  "unit": "bpm"
}
```

**Erwartet:** 400 Bad Request  
**Actual:** 500 Internal Server Error ❌

**Stack Trace:** Exception wird nicht abgefangen, SQL crasht

**Deine Aufgabe:** Finde die Ursache und implementiere Input-Validierung.

---

### Bug 2: Alert-Schwellenwerte sind hardcoded, nicht konfigurierbar

**Beobachtung:**

1. HR-Warnung ist fest auf 120 bpm eingestellt
2. Es gibt keine API um die Schwelle zu ändern
3. O2SAT-Schwelle wird nicht beachtet

**Erwartet:** Schwellenwerte in `alert_thresholds` Tabelle speichern, dynamisch laden  
**Actual:** Hardcoded im Service

**Deine Aufgabe:** 
- Erstelle `AlertThreshold` Entity
- Erstelle Repository/Service für Schwellenwerte
- Implementiere `AlertEvaluator` der Schwellen prüft

---

### Bug 3: Vitalzeichen-Abfrage zeigt zu viele Daten

**Beobachtung:**

1. GET `/api/patients/1/vitals` lädt ALLE Vitalzeichen
2. Bei 10.000+ Einträgen wird der Request langsam
3. Frontend crasht bei großen Datasets

**Erwartet:** 
- Pagination (z.B. 50 pro Seite)
- Filter nach Typ
- Nur letzte 24h

**Actual:** Alles wird geladen

**Deine Aufgabe:**
- Implementiere Pagination in Repository
- Filtermöglichkeit nach Type hinzufügen
- Optimiere Query mit Indizes

---

## ✅ Checkliste

- [ ] Story 1: Vitalzeichen speichern funktioniert + Tests grün
- [ ] Story 2: Aktuelle Vitalzeichen abrufen + Tests grün
- [ ] Story 3: Alert-Validator + Tests grün
- [ ] Bug 1: Input-Validierung implementiert + getestet
- [ ] Bug 2: AlertThreshold Entity + konfig. Schwellen + getestet
- [ ] Bug 3: Pagination + Filter implementiert + getestet
- [ ] Alle Tests grün: `mvn test`
- [ ] Frontend: Keine Console Errors
- [ ] Git: Aussagekräftige Commits
- [ ] Code-Style: Keine Raw SQL, Exception-Handling überall

---

## 🚀 Start

```bash
# Terminal 1: Backend + Frontend
mvn quarkus:dev
# Browser: http://localhost:8080

# Terminal 2: Tests während Entwicklung
mvn test

# Terminal 3: Code Coverage
mvn jacoco:report
# Open: target/site/jacoco/index.html
```

**Starter Code ist unter `src/main/java/de/klinik/vitals/` und `src/main/webapp/`**

---

## 💡 Tipps

- Lies die Fehler-Messages genau (Stack Traces sind deine Freunde!)
- Debugge schrittweise: Backend zuerst, dann Frontend
- Tests helfen bei der Validierung
- Nutze H2 Console um DB zu inspizieren: http://localhost:8080/h2-console
- Schreib Tests WÄHREND du entwickelst, nicht danach

**Viel Erfolg!** 🎯
