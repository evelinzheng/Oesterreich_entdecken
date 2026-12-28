# SQLite-Datenbank

Das Datenbankschema liegt in `src/Datenbank/schema.sql`, Beispieldaten stehen in
`src/Datenbank/seed.sql`. Die SQL-Tabellen entsprechen den vorhandenen Klassen
`Datenbank.Tbl_Bundesland`, `Tbl_Kategorie`, `Tbl_Ort`, `Tbl_Aktivitaet`,
`Tbl_Ort_Aktivitaet`, `Tbl_Tipp`, `Tbl_Geschichte` und `Tbl_Foto`.

## Einmaliger Aufbau

Im Projektordner `Oesterreich_entdecken` eine neue, leere Datenbank anlegen und
beide Skripte in dieser Reihenfolge ausführen:

```sh
sqlite3 oesterreich_entdecken.sqlite < src/Datenbank/schema.sql
sqlite3 oesterreich_entdecken.sqlite < src/Datenbank/seed.sql
```

Die Skripte löschen keine vorhandenen Tabellen oder Datensätze. Die Seed-Datensätze
verwenden feste IDs und `INSERT OR IGNORE`, damit das Einspielen wiederholbar ist;
für einen reproduzierbaren Erstaufbau eine neue SQLite-Datei verwenden.

## Tabellen und Regeln

- `bundesland` enthält die neun österreichischen Bundesländer.
- `kategorie` enthält fünf Kategorien mit eindeutigen Hex-Pinfarben.
- `ort` speichert Name, Pflichtbeschreibung, optionalen Adresstext, Koordinaten,
  Bundesland, Kategorie und Aktiv-Status. Breitengrad und Längengrad sind auf
  gültige Wertebereiche beschränkt.
- `aktivitaet` und `ort_aktivitaet` modellieren Aktivitäten mit einer
  Viele-zu-viele-Verknüpfung zu Orten.
- `tipp`, `geschichte` und `foto` gehören jeweils zu einem Ort. Foto-Pfade sind
  relativ; die Beispieldaten verweisen auf Platzhalterpfade, nicht auf mitgelieferte
  Bilddateien.
- Fremdschlüssel werden in jeder Verbindung durch `DbController.connect(...)`
  eingeschaltet. Ortsabhängige Inhalte werden beim Löschen eines Ortes mitgelöscht;
  Bundesländer und Kategorien mit referenzierten Orten können nicht entfernt werden.

JDBC-Verbindungen und Tabellenzugriffe verwenden `Datenbank.DbController` sowie
die vorhandenen `Tbl_*`-Klassen. Werte werden über `PreparedStatement`-Parameter
übergeben. Beispiel: `Tbl_Ort.insert(connection, bundeslandId, kategorieId, name,
beschreibung, adresse, breitengrad, laengengrad)`. Bei allen Verbindungen müssen
die Ressourcen mit try-with-resources geschlossen werden.

Die Beispieldaten sind illustrative Projektinhalte und Fotos sind nicht enthalten.
Im Repository liegt ein UI-Mock-up, jedoch kein separates Projekthandbuch mit
weiteren fachlichen Felddefinitionen.
