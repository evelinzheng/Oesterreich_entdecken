PRAGMA foreign_keys = ON;

INSERT OR IGNORE INTO bundesland (id, name) VALUES
    (1, 'Burgenland'),
    (2, 'Kärnten'),
    (3, 'Niederösterreich'),
    (4, 'Oberösterreich'),
    (5, 'Salzburg'),
    (6, 'Steiermark'),
    (7, 'Tirol'),
    (8, 'Vorarlberg'),
    (9, 'Wien');

INSERT OR IGNORE INTO kategorie (id, name, pin_farbe) VALUES
    (1, 'Natur', '#2E7D32'),
    (2, 'Kultur', '#1565C0'),
    (3, 'Geschichte', '#8E24AA'),
    (4, 'Architektur', '#EF6C00'),
    (5, 'Familie', '#D81B60');

INSERT OR IGNORE INTO aktivitaet (id, name, beschreibung) VALUES
    (1, 'Spaziergang', 'Die Umgebung zu Fuß erkunden.'),
    (2, 'Aussicht genießen', 'Aussichtspunkte und Panoramablicke entdecken.'),
    (3, 'Besichtigung', 'Das Bauwerk oder die Ausstellung vor Ort besichtigen.'),
    (4, 'Wandern', 'Eine ausgewiesene Wanderroute in der Umgebung nutzen.'),
    (5, 'Altstadt erkunden', 'Historische Gassen und Plätze entdecken.'),
    (6, 'Bootsfahrt', 'Die Umgebung vom Wasser aus erleben.');

INSERT OR IGNORE INTO ort
    (id, bundesland_id, kategorie_id, name, beschreibung, adresse, breitengrad, laengengrad, aktiv)
VALUES
    (1, 7, 1, 'Großglockner', 'Höchster Berg Österreichs mit hochalpiner Aussicht.',
        'Großglockner-Hochalpenstraße', 47.0742, 12.6936, 1),
    (2, 9, 4, 'Stephansdom', 'Gotischer Dom im Herzen der Wiener Innenstadt.',
        'Stephansplatz 3, 1010 Wien', 48.2085, 16.3731, 1),
    (3, 9, 4, 'Schloss Schönbrunn', 'Historische Schlossanlage mit weitläufigem Park.',
        'Schönbrunner Schloßstraße, 1130 Wien', 48.1845, 16.3122, 1),
    (4, 7, 4, 'Goldenes Dachl', 'Wahrzeichen der Innsbrucker Altstadt.',
        'Herzog-Friedrich-Straße 15, 6020 Innsbruck', 47.2683, 11.3933, 1),
    (5, 5, 3, 'Festung Hohensalzburg', 'Mittelalterliche Festung über der Salzburger Altstadt.',
        'Mönchsberg 34, 5020 Salzburg', 47.7949, 13.0477, 1),
    (6, 3, 3, 'Stift Melk', 'Benediktinerstift oberhalb der Donau.',
        'Abt-Berthold-Dietmayr-Straße 1, 3390 Melk', 48.2271, 15.3317, 1),
    (7, 4, 1, 'Pöstlingberg', 'Aussichtspunkt über Linz mit Blick auf die Donau.',
        'Pöstlingberg, 4040 Linz', 48.3228, 14.2549, 1),
    (8, 8, 2, 'Kunsthaus Bregenz', 'Museum für zeitgenössische Kunst am Bodensee.',
        'Karl-Tizian-Platz 1, 6900 Bregenz', 47.5051, 9.7471, 1),
    (9, 6, 2, 'Grazer Schlossberg', 'Historischer Hügel mit Aussicht auf die Grazer Altstadt.',
        'Schlossberg, 8010 Graz', 47.0758, 15.4371, 1),
    (10, 2, 2, 'Lindwurmbrunnen', 'Wahrzeichen am Neuen Platz in Klagenfurt.',
        'Neuer Platz, 9020 Klagenfurt am Wörthersee', 46.6247, 14.3053, 1);

INSERT OR IGNORE INTO ort_aktivitaet (ort_id, aktivitaet_id) VALUES
    (1, 2), (1, 4),
    (2, 3), (2, 5),
    (3, 1), (3, 3),
    (4, 3), (4, 5),
    (5, 2), (5, 3),
    (6, 3), (6, 6),
    (7, 1), (7, 2),
    (8, 3), (8, 5),
    (9, 1), (9, 2),
    (10, 1), (10, 5);

INSERT OR IGNORE INTO tipp (id, ort_id, titel, text) VALUES
    (1, 1, 'Wetter prüfen', 'Vor dem Besuch aktuelle Wetter- und Straßenbedingungen prüfen.'),
    (2, 2, 'Besuchszeit', 'Am frühen Morgen ist der Stephansplatz oft ruhiger.'),
    (3, 3, 'Park einplanen', 'Für den Schlosspark ausreichend Zeit einplanen.'),
    (4, 4, 'Altstadt zu Fuß', 'Das Goldene Dachl lässt sich gut mit einem Altstadtspaziergang verbinden.'),
    (5, 5, 'Aufstieg', 'Bequeme Schuhe für den Weg zur Festung mitnehmen.'),
    (6, 6, 'Anreise', 'Das Stift ist vom Bahnhof Melk aus zu Fuß erreichbar.'),
    (7, 7, 'Aussicht', 'Bei klarer Sicht reicht der Blick weit über Linz und die Donau.'),
    (8, 8, 'Ausstellungen', 'Öffnungszeiten und aktuelle Ausstellungen vorab prüfen.'),
    (9, 9, 'Sonnenuntergang', 'Der Schlossberg bietet einen schönen Blick über die Dächer von Graz.'),
    (10, 10, 'Innenstadt', 'Der Lindwurmbrunnen liegt zentral und ist gut zu Fuß erreichbar.');

INSERT OR IGNORE INTO geschichte (id, ort_id, titel, text) VALUES
    (1, 1, 'Erstbesteigung', 'Die Erstbesteigung des Großglockners gelang 1800 im Rahmen einer Expedition.'),
    (2, 2, 'Wiener Wahrzeichen', 'Der Stephansdom prägt seit Jahrhunderten das Zentrum Wiens.'),
    (3, 3, 'Kaiserliche Sommerresidenz', 'Schönbrunn diente den Habsburgern über Generationen als Sommerresidenz.'),
    (4, 4, 'Goldenes Dach', 'Das vergoldete Kupferdach gab dem Innsbrucker Wahrzeichen seinen Namen.'),
    (5, 5, 'Burg über der Stadt', 'Die Festung Hohensalzburg wurde ab dem 11. Jahrhundert ausgebaut.'),
    (6, 6, 'Stift an der Donau', 'Das Stift Melk ist seit dem Mittelalter ein bedeutender Ort des Klosterlebens.'),
    (7, 7, 'Linzblick', 'Der Pöstlingberg ist seit langem ein beliebtes Ausflugsziel oberhalb von Linz.'),
    (8, 8, 'Kunst am Bodensee', 'Das Kunsthaus Bregenz wurde als Ausstellungshaus für zeitgenössische Kunst eröffnet.'),
    (9, 9, 'Grazer Wahrzeichen', 'Der Schlossberg war über Jahrhunderte ein wichtiger Teil der Stadtbefestigung.'),
    (10, 10, 'Stadtwappen', 'Der Lindwurmbrunnen greift die Drachenfigur aus dem Klagenfurter Stadtwappen auf.');

INSERT OR IGNORE INTO foto (id, ort_id, dateipfad, bildunterschrift) VALUES
    (1, 1, 'bilder/orte/grossglockner.jpg', 'Blick auf den Großglockner'),
    (2, 2, 'bilder/orte/stephansdom.jpg', 'Stephansdom am Stephansplatz'),
    (3, 3, 'bilder/orte/schoenbrunn.jpg', 'Schloss Schönbrunn'),
    (4, 4, 'bilder/orte/goldenes-dachl.jpg', 'Das Goldene Dachl'),
    (5, 5, 'bilder/orte/hohensalzburg.jpg', 'Festung Hohensalzburg'),
    (6, 6, 'bilder/orte/stift-melk.jpg', 'Stift Melk an der Donau'),
    (7, 7, 'bilder/orte/poestlingberg.jpg', 'Aussicht vom Pöstlingberg'),
    (8, 8, 'bilder/orte/kunsthaus-bregenz.jpg', 'Kunsthaus Bregenz'),
    (9, 9, 'bilder/orte/schlossberg-graz.jpg', 'Blick vom Grazer Schlossberg'),
    (10, 10, 'bilder/orte/lindwurmbrunnen.jpg', 'Lindwurmbrunnen in Klagenfurt');
