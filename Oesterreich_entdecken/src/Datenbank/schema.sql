PRAGMA foreign_keys = ON;

CREATE TABLE IF NOT EXISTS bundesland (
    id INTEGER PRIMARY KEY,
    name TEXT NOT NULL UNIQUE CHECK (length(trim(name)) > 0)
);

CREATE TABLE IF NOT EXISTS kategorie (
    id INTEGER PRIMARY KEY,
    name TEXT NOT NULL UNIQUE CHECK (length(trim(name)) > 0),
    pin_farbe TEXT NOT NULL UNIQUE
        CHECK (pin_farbe GLOB '#[0-9A-Fa-f][0-9A-Fa-f][0-9A-Fa-f][0-9A-Fa-f][0-9A-Fa-f][0-9A-Fa-f]')
);

CREATE TABLE IF NOT EXISTS ort (
    id INTEGER PRIMARY KEY,
    bundesland_id INTEGER NOT NULL,
    kategorie_id INTEGER NOT NULL,
    name TEXT NOT NULL CHECK (length(trim(name)) > 0),
    beschreibung TEXT NOT NULL CHECK (length(trim(beschreibung)) > 0),
    adresse TEXT,
    breitengrad REAL NOT NULL CHECK (breitengrad BETWEEN -90 AND 90),
    laengengrad REAL NOT NULL CHECK (laengengrad BETWEEN -180 AND 180),
    aktiv INTEGER NOT NULL DEFAULT 1 CHECK (aktiv IN (0, 1)),
    FOREIGN KEY (bundesland_id) REFERENCES bundesland(id) ON UPDATE CASCADE ON DELETE RESTRICT,
    FOREIGN KEY (kategorie_id) REFERENCES kategorie(id) ON UPDATE CASCADE ON DELETE RESTRICT
);

CREATE INDEX IF NOT EXISTS idx_ort_bundesland ON ort (bundesland_id);
CREATE INDEX IF NOT EXISTS idx_ort_kategorie ON ort (kategorie_id);
CREATE INDEX IF NOT EXISTS idx_ort_aktiv ON ort (aktiv);

CREATE TABLE IF NOT EXISTS aktivitaet (
    id INTEGER PRIMARY KEY,
    name TEXT NOT NULL UNIQUE CHECK (length(trim(name)) > 0),
    beschreibung TEXT NOT NULL CHECK (length(trim(beschreibung)) > 0)
);

CREATE TABLE IF NOT EXISTS ort_aktivitaet (
    ort_id INTEGER NOT NULL,
    aktivitaet_id INTEGER NOT NULL,
    PRIMARY KEY (ort_id, aktivitaet_id),
    FOREIGN KEY (ort_id) REFERENCES ort(id) ON UPDATE CASCADE ON DELETE CASCADE,
    FOREIGN KEY (aktivitaet_id) REFERENCES aktivitaet(id) ON UPDATE CASCADE ON DELETE CASCADE
);

CREATE INDEX IF NOT EXISTS idx_ort_aktivitaet_aktivitaet ON ort_aktivitaet (aktivitaet_id);

CREATE TABLE IF NOT EXISTS tipp (
    id INTEGER PRIMARY KEY,
    ort_id INTEGER NOT NULL,
    titel TEXT NOT NULL CHECK (length(trim(titel)) > 0),
    text TEXT NOT NULL CHECK (length(trim(text)) > 0),
    FOREIGN KEY (ort_id) REFERENCES ort(id) ON UPDATE CASCADE ON DELETE CASCADE
);

CREATE INDEX IF NOT EXISTS idx_tipp_ort ON tipp (ort_id);

CREATE TABLE IF NOT EXISTS geschichte (
    id INTEGER PRIMARY KEY,
    ort_id INTEGER NOT NULL,
    titel TEXT NOT NULL CHECK (length(trim(titel)) > 0),
    text TEXT NOT NULL CHECK (length(trim(text)) > 0),
    FOREIGN KEY (ort_id) REFERENCES ort(id) ON UPDATE CASCADE ON DELETE CASCADE
);

CREATE INDEX IF NOT EXISTS idx_geschichte_ort ON geschichte (ort_id);

CREATE TABLE IF NOT EXISTS foto (
    id INTEGER PRIMARY KEY,
    ort_id INTEGER NOT NULL,
    dateipfad TEXT NOT NULL
        CHECK (length(trim(dateipfad)) > 0
            AND substr(dateipfad, 1, 1) <> '/'
            AND substr(dateipfad, 1, 1) <> char(92)
            AND substr(dateipfad, 2, 1) <> ':'
            AND instr(dateipfad, '://') = 0),
    bildunterschrift TEXT NOT NULL CHECK (length(trim(bildunterschrift)) > 0),
    FOREIGN KEY (ort_id) REFERENCES ort(id) ON UPDATE CASCADE ON DELETE CASCADE
);

CREATE INDEX IF NOT EXISTS idx_foto_ort ON foto (ort_id);
