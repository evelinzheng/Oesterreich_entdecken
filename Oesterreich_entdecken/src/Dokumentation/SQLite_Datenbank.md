# SQLite-Datenbank

Das Datenbankschema liegt in `src/Datenbank/schema.sql`, Beispieldaten stehen in
`src/Datenbank/seed.sql`. Die SQL-Tabellen entsprechen den vorhandenen Klassen
`Datenbank.Tbl_Bundesland`, `Tbl_Kategorie`, `Tbl_Ort`, `Tbl_Aktivitaet`,
`Tbl_Ort_Aktivitaet`, `Tbl_Tipp`, `Tbl_Geschichte` und `Tbl_Foto`.

## Datenbankstart

Beim Start von `app._Main_App` wird der Projektordner anhand
der SQLite-Skripte gefunden. Die Anwendung legt bei Bedarf den Ordner `data` und
die Datenbank `data/oesterreich_entdecken.sqlite` im Projektordner an und führt
`schema.sql` sowie `seed.sql` in einer Transaktion aus. Das geschieht auch bei
späteren Starts, um fehlende Tabellen oder Seed-Daten zu ergänzen; Schema und
Seed sind idempotent, daher entstehen keine doppelten Beispieldatensätze. Der
lokale Datenordner wird nicht versioniert.

Optional lassen sich die Skripte manuell mit SQLite ausführen; dafür muss der
Ordner `data` vorher angelegt werden:

```sh
sqlite3 data/oesterreich_entdecken.sqlite < src/Datenbank/schema.sql
sqlite3 data/oesterreich_entdecken.sqlite < src/Datenbank/seed.sql
```

Die Skripte löschen keine Tabellen oder Nutzerdatensätze. `seed.sql` verwendet
feste IDs, aktualisiert die zehn alten Beispielorte nur, wenn ID und alter
Beispielname übereinstimmen, und fügt weitere Orte nur bei freien IDs ein.
Aktivitäten und Verknüpfungen werden idempotent ergänzt. Die zuvor angelegten
Platzhalter-Fotopfade werden entfernt; neue Fotoeinträge werden nicht angelegt,
solange keine zugehörigen Dateien vorhanden sind.

## Tabellen und Regeln

- `bundesland` enthält die neun österreichischen Bundesländer.
- `kategorie` enthält fünf Kategorien mit eindeutigen Hex-Pinfarben.
- `ort` enthält 45 aktive, anhand der verlinkten OpenStreetMap-Objekte geprüfte Orte:
  genau fünf je Bundesland. Name, Beschreibung, Ortstext, Koordinaten, Bundesland,
  Kategorie und Aktiv-Status sind gespeichert. Breitengrad und Längengrad sind auf
  gültige Wertebereiche beschränkt.
- `aktivitaet` und `ort_aktivitaet` modellieren Aktivitäten mit einer
  Viele-zu-viele-Verknüpfung zu Orten.
- `tipp`, `geschichte` und `foto` gehören jeweils zu einem Ort. Es gibt keine
  Beispieldatensätze in `foto`, da im Projekt keine passenden Bilddateien vorhanden
  sind.
- Fremdschlüssel werden in jeder Verbindung durch `DbController.connect(...)`
  eingeschaltet. Ortsabhängige Inhalte werden beim Löschen eines Ortes mitgelöscht;
  Bundesländer und Kategorien mit referenzierten Orten können nicht entfernt werden.

JDBC-Verbindungen und Tabellenzugriffe verwenden `Datenbank.DbController` sowie
die vorhandenen `Tbl_*`-Klassen. Werte werden über `PreparedStatement`-Parameter
übergeben. Beispiel: `Tbl_Ort.insert(connection, bundeslandId, kategorieId, name,
beschreibung, adresse, breitengrad, laengengrad)`. Bei allen Verbindungen müssen
die Ressourcen mit try-with-resources geschlossen werden.

## Hauptanwendung

In Eclipse `app._Main_App` als Java-Anwendung ausführen. Der ältere Einstieg
`openStreetMap._Main_openStreetMap` leitet ebenfalls dorthin weiter. Das
Hauptfenster lädt aktive Orte aus SQLite in die Karte. Suchbegriff, Bundesland-
und Kategorieauswahl filtern direkt über parametrisierte DB-Abfragen. Marker
verwenden die Pinfarbe der Kategorie; Anklicken zeigt Bundesland, Kategorie,
Beschreibung und verknüpfte Aktivitäten. Das Zahnrad öffnet die tabellarische
Ortsübersicht. Orte ohne Aktivität zeigen „Keine Aktivitäten hinterlegt“.
Initialisierungs- und Abfragefehler werden mit einer verständlichen Meldung
angezeigt.

Die Eclipse-Konfiguration bindet SQLite über
`ExternalJars/sqlite-jdbc-3.36.0.3.jar` ein. Für die Kartenansicht wird außerdem
`ExternalJars/JMapViewer-1.14.1.jar` benötigt. Beide Einträge sind relativ zum
Projektordner; der SQLite-Treiber wird beim Öffnen einer Datenbankverbindung
explizit geladen.

## Geprüfte Orte und Quellen

Ortsnamen und Koordinaten wurden am 28.12.2026 über OpenStreetMap/Nominatim
abgeglichen. Die Links führen direkt zu den geprüften Kartenobjekten; die
Koordinaten in der Seed-Datei stammen aus diesen Objekten.

- **Burgenland:** [Schloss Esterházy](https://www.openstreetmap.org/relation/225040),
  [Burg Forchtenstein](https://www.openstreetmap.org/way/69810081),
  [Schloss Halbturn](https://www.openstreetmap.org/way/92039111),
  [Burg Güssing](https://www.openstreetmap.org/way/339559100),
  [Burg Lockenhaus](https://www.openstreetmap.org/way/366174726).
- **Kärnten:** [Besucherzentrum Kaiser-Franz-Josefs-Höhe](https://www.openstreetmap.org/node/288378097),
  [Lindwurmbrunnen](https://www.openstreetmap.org/way/222375779),
  [Burg Hochosterwitz](https://www.openstreetmap.org/way/122050909),
  [Pyramidenkogel](https://www.openstreetmap.org/node/9897464798),
  [Minimundus](https://www.openstreetmap.org/way/1195098065).
- **Niederösterreich:** [Stift Melk](https://www.openstreetmap.org/way/41656763),
  [Stift Göttweig](https://www.openstreetmap.org/way/558772862),
  [Schloss Grafenegg](https://www.openstreetmap.org/relation/3593839),
  [Burgruine Dürnstein](https://www.openstreetmap.org/way/25730418),
  [Schaubergwerk Seegrotte Hinterbrühl](https://www.openstreetmap.org/node/2963021676).
- **Oberösterreich:** [Pöstlingberg](https://www.openstreetmap.org/node/101609056),
  [Salzwelten Hallstatt](https://www.openstreetmap.org/way/153220400),
  [Stift St. Florian](https://www.openstreetmap.org/relation/138930),
  [Seeschloss Ort](https://www.openstreetmap.org/relation/1324213),
  [Ars Electronica Center](https://www.openstreetmap.org/way/31340724).
- **Salzburg:** [Festung Hohensalzburg](https://www.openstreetmap.org/way/58379993),
  [Schloss Mirabell](https://www.openstreetmap.org/relation/324384),
  [Mozarts Geburtshaus](https://www.openstreetmap.org/way/64132876),
  [Besucherzentrum Eisriesenwelt](https://www.openstreetmap.org/way/256715412),
  [Krimmler Wasserfälle](https://www.openstreetmap.org/node/88863133).
- **Steiermark:** [Grazer Schloßberg](https://www.openstreetmap.org/way/1187612538),
  [Schloss Eggenberg](https://www.openstreetmap.org/relation/1226855),
  [Grüner See](https://www.openstreetmap.org/way/24752055),
  [Zotter Schokoladen Manufaktur](https://www.openstreetmap.org/way/115798606),
  [Erzberg](https://www.openstreetmap.org/relation/20698225).
- **Tirol:** [Goldenes Dachl](https://www.openstreetmap.org/way/377700239),
  [Bergisel-Sprungschanze](https://www.openstreetmap.org/way/98627547),
  [Schloss Ambras](https://www.openstreetmap.org/relation/1432849),
  [Swarovski Kristallwelten](https://www.openstreetmap.org/relation/4845290),
  [Münze Hall](https://www.openstreetmap.org/way/118720849).
- **Vorarlberg:** [Kunsthaus Bregenz](https://www.openstreetmap.org/way/118761081),
  [Festspiel- und Kongresshaus Bregenz](https://www.openstreetmap.org/way/1199391049),
  [Schattenburg](https://www.openstreetmap.org/way/25210902),
  [Pfänderbahn Bergstation](https://www.openstreetmap.org/node/266423501),
  [Jüdisches Museum Hohenems](https://www.openstreetmap.org/way/135405103).
- **Wien:** [Stephansdom](https://www.openstreetmap.org/way/212496461),
  [Schloss Schönbrunn](https://www.openstreetmap.org/way/8756754),
  [Oberes Belvedere](https://www.openstreetmap.org/way/5887599),
  [Hofburg](https://www.openstreetmap.org/relation/3898175),
  [Riesenrad](https://www.openstreetmap.org/way/97979331).

Kartendaten: [OpenStreetMap](https://www.openstreetmap.org/), lizenziert unter
[ODbL](https://www.openstreetmap.org/copyright).
