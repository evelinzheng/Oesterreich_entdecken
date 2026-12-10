-- Österreich entdecken SQLite schema (version 1).
-- It is safe to run more than once. Existing records are preserved; starter rows
-- are inserted only when their IDs are not already present.
-- The Java application initializes this script on startup. To initialize manually:
-- sqlite3 data/oesterreich_entdecken.sqlite < src/Datenbank/schema.sql

PRAGMA foreign_keys = ON;

CREATE TABLE IF NOT EXISTS Bundesland (
    id INTEGER PRIMARY KEY,
    name TEXT NOT NULL UNIQUE,
    kuerzel TEXT NOT NULL UNIQUE,
    hauptstadt TEXT NOT NULL,
    beschreibung TEXT,
    sort_order INTEGER NOT NULL DEFAULT 0
);

CREATE TABLE IF NOT EXISTS Kategorie (
    id INTEGER PRIMARY KEY,
    name TEXT NOT NULL UNIQUE,
    beschreibung TEXT,
    farbe TEXT NOT NULL DEFAULT '#336699',
    icon TEXT,
    sort_order INTEGER NOT NULL DEFAULT 0,
    aktiv INTEGER NOT NULL DEFAULT 1 CHECK (aktiv IN (0, 1))
);

CREATE TABLE IF NOT EXISTS Aktivitaet (
    id INTEGER PRIMARY KEY,
    name TEXT NOT NULL UNIQUE,
    beschreibung TEXT,
    typ TEXT NOT NULL,
    dauer_minuten INTEGER CHECK (dauer_minuten IS NULL OR dauer_minuten > 0),
    schwierigkeit TEXT,
    saison TEXT
);

CREATE TABLE IF NOT EXISTS Ort (
    id INTEGER PRIMARY KEY,
    name TEXT NOT NULL,
    beschreibung TEXT NOT NULL,
    latitude REAL NOT NULL CHECK (latitude BETWEEN -90 AND 90),
    longitude REAL NOT NULL CHECK (longitude BETWEEN -180 AND 180),
    bundesland_id INTEGER NOT NULL REFERENCES Bundesland(id),
    kategorie_id INTEGER NOT NULL REFERENCES Kategorie(id),
    aktiv INTEGER NOT NULL DEFAULT 1 CHECK (aktiv IN (0, 1)),
    UNIQUE (name, bundesland_id)
);

CREATE TABLE IF NOT EXISTS Foto (
    id INTEGER PRIMARY KEY,
    ort_id INTEGER NOT NULL REFERENCES Ort(id) ON DELETE CASCADE,
    dateipfad TEXT NOT NULL,
    bildunterschrift TEXT,
    alternativtext TEXT,
    sort_order INTEGER NOT NULL DEFAULT 0,
    titelbild INTEGER NOT NULL DEFAULT 0 CHECK (titelbild IN (0, 1))
);

CREATE TABLE IF NOT EXISTS Geschichte (
    id INTEGER PRIMARY KEY,
    ort_id INTEGER NOT NULL REFERENCES Ort(id) ON DELETE CASCADE,
    titel TEXT NOT NULL,
    inhalt TEXT NOT NULL,
    zeitraum TEXT,
    quelle TEXT,
    sort_order INTEGER NOT NULL DEFAULT 0
);

CREATE TABLE IF NOT EXISTS Tipp (
    id INTEGER PRIMARY KEY,
    ort_id INTEGER NOT NULL REFERENCES Ort(id) ON DELETE CASCADE,
    titel TEXT NOT NULL,
    inhalt TEXT NOT NULL,
    saison TEXT,
    sort_order INTEGER NOT NULL DEFAULT 0,
    aktiv INTEGER NOT NULL DEFAULT 1 CHECK (aktiv IN (0, 1))
);

CREATE TABLE IF NOT EXISTS Ort_Aktivitaet (
    ort_id INTEGER NOT NULL REFERENCES Ort(id) ON DELETE CASCADE,
    aktivitaet_id INTEGER NOT NULL REFERENCES Aktivitaet(id) ON DELETE CASCADE,
    hinweis TEXT,
    dauer_minuten INTEGER CHECK (dauer_minuten IS NULL OR dauer_minuten > 0),
    sort_order INTEGER NOT NULL DEFAULT 0,
    empfohlen INTEGER NOT NULL DEFAULT 0 CHECK (empfohlen IN (0, 1)),
    PRIMARY KEY (ort_id, aktivitaet_id)
);

CREATE INDEX IF NOT EXISTS idx_ort_aktiv_name ON Ort(aktiv, name);
CREATE INDEX IF NOT EXISTS idx_ort_bundesland ON Ort(bundesland_id);
CREATE INDEX IF NOT EXISTS idx_ort_kategorie ON Ort(kategorie_id);
CREATE INDEX IF NOT EXISTS idx_foto_ort ON Foto(ort_id);
CREATE INDEX IF NOT EXISTS idx_geschichte_ort ON Geschichte(ort_id);
CREATE INDEX IF NOT EXISTS idx_tipp_ort ON Tipp(ort_id);
CREATE INDEX IF NOT EXISTS idx_ort_aktivitaet_aktivitaet ON Ort_Aktivitaet(aktivitaet_id);

INSERT OR IGNORE INTO Bundesland (id, name, kuerzel, hauptstadt, beschreibung, sort_order) VALUES
    (1, 'Burgenland', 'AT-1', 'Eisenstadt', NULL, 1),
    (2, 'Kärnten', 'AT-2', 'Klagenfurt am Wörthersee', NULL, 2),
    (3, 'Niederösterreich', 'AT-3', 'St. Pölten', NULL, 3),
    (4, 'Oberösterreich', 'AT-4', 'Linz', NULL, 4),
    (5, 'Salzburg', 'AT-5', 'Salzburg', NULL, 5),
    (6, 'Steiermark', 'AT-6', 'Graz', NULL, 6),
    (7, 'Tirol', 'AT-7', 'Innsbruck', NULL, 7),
    (8, 'Vorarlberg', 'AT-8', 'Bregenz', NULL, 8),
    (9, 'Wien', 'AT-9', 'Wien', NULL, 9);

INSERT OR IGNORE INTO Kategorie (id, name, beschreibung, farbe, icon, sort_order, aktiv) VALUES
    (1, 'Natur', 'Berge und Naturziele', '#2E8B57', 'nature', 1, 1),
    (2, 'Sehenswürdigkeit', 'Bekannte Orte und Wahrzeichen', '#336699', 'landmark', 2, 1),
    (3, 'Architektur', 'Bauwerke und architektonische Ziele', '#8A5A44', 'architecture', 3, 1),
    (4, 'Historischer Ort', 'Historische Bauwerke und Kulturstätten', '#8B6F47', 'history', 4, 1),
    (5, 'Aussichtspunkt', 'Orte mit besonderer Aussicht', '#D18B00', 'viewpoint', 5, 1);

INSERT OR IGNORE INTO Ort (
    id, name, beschreibung, latitude, longitude, bundesland_id, kategorie_id, aktiv
) VALUES
    (1, 'Großglockner', 'Höhe: 3.798 m\nHöchster Berg Österreichs', 47.0742, 12.6936, 2, 1, 1),
    (2, 'Stephansdom', 'Berühmter Dom im Herzen Wiens', 48.2085, 16.3731, 9, 3, 1),
    (3, 'Schloss Schönbrunn', 'Bekanntes Schloss in Wien', 48.1845, 16.3122, 9, 4, 1),
    (4, 'Goldenes Dachl', 'Wahrzeichen der Innsbrucker Altstadt', 47.2683, 11.3933, 7, 3, 1),
    (5, 'Festung Hohensalzburg', 'Historische Burg in Salzburg', 47.7949, 13.0477, 5, 4, 1),
    (6, 'Stift Melk', 'Berühmtes Benediktinerstift an der Donau', 48.2271, 15.3317, 3, 4, 1),
    (7, 'Pöstlingberg', 'Bekannter Aussichtspunkt in Linz', 48.3228, 14.2549, 4, 5, 1);
