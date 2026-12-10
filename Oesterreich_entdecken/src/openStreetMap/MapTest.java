package openStreetMap;

import javax.swing.JFrame;
import org.openstreetmap.gui.jmapviewer.JMapViewer;
import org.openstreetmap.gui.jmapviewer.Coordinate;
import org.openstreetmap.gui.jmapviewer.MapMarkerDot;
import javax.swing.JOptionPane;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JPanel;
import java.awt.BorderLayout;

/****************************************************************************************************
 * 
 * TODO (lösche TODO und füge hier deinen Kommentar ein!)
 *
 * @author Evelin Zheng
 * @version 1.0
 *
 ****************************************************************************************************
 */

public class MapTest extends JFrame
{
    public MapTest() {

        setTitle("OpenStreetMap - Österreich");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Karte erstellen
        JMapViewer map = new JMapViewer();

        // Startposition: Österreich
        map.setDisplayPosition(
            new Coordinate(47.7, 13.8), 7
        );

        // Namen der Orte
        String[] namen = {
            "Großglockner",
            "Stephansdom",
            "Schloss Schönbrunn",
            "Goldenes Dachl",
            "Festung Hohensalzburg",
            "Stift Melk",
            "Pöstlingberg"
        };

        // Koordinaten der Orte
        double[] lat = {
            47.0742, 48.2085, 48.1845,
            47.2683, 47.7949, 48.2271, 48.3228
        };

        double[] lon = {
            12.6936, 16.3731, 16.3122,
            11.3933, 13.0477, 15.3317, 14.2549
        };

        // Informationen der Orte
        String[] infos = {
            "Höhe: 3.798 m\nHöchster Berg Österreichs",
            "Berühmter Dom im Herzen Wiens",
            "Bekanntes Schloss in Wien",
            "Wahrzeichen der Innsbrucker Altstadt",
            "Historische Burg in Salzburg",
            "Berühmtes Benediktinerstift an der Donau",
            "Bekannter Aussichtspunkt in Linz"
        };

        // Marker erstellen
        for (int i = 0; i < namen.length; i++) {

            map.addMapMarker(new MapMarkerDot(
                namen[i],
                new Coordinate(lat[i], lon[i])
            ));
        }

        // Suchfeld erstellen
        JPanel suchPanel = new JPanel();

        JTextField suchfeld = new JTextField(20);
        JButton suchButton = new JButton("Suchen");

        suchPanel.add(suchfeld);
        suchPanel.add(suchButton);

        // Suchfunktion
        suchButton.addActionListener(e -> {

            String suche = suchfeld.getText().trim();

            boolean gefunden = false;

            for (int i = 0; i < namen.length; i++) {

                if (namen[i].equalsIgnoreCase(suche)) {

                    map.setDisplayPosition(
                        new Coordinate(lat[i], lon[i]), 12
                    );

                    gefunden = true;
                    break;
                }
            }

            if (!gefunden) {

                JOptionPane.showMessageDialog(
                    this,
                    "Ort nicht gefunden!",
                    "Suche",
                    JOptionPane.WARNING_MESSAGE
                );
            }
        });

        // Mausklick auf der Karte erkennen
        map.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                Point klick = e.getPoint();

                // Alle Orte überprüfen
                for (int i = 0; i < namen.length; i++) {

                    Point marker = map.getMapPosition(
                        lat[i], lon[i]
                    );

                    if (marker != null) {

                        double abstand = marker.distance(klick);

                        // Prüfen, ob Marker angeklickt wurde
                        if (abstand < 15) {

                            JOptionPane.showMessageDialog(
                                map,
                                infos[i],
                                namen[i],
                                JOptionPane.INFORMATION_MESSAGE
                            );

                            break;
                        }
                    }
                }
            }
        });

        // Suchfeld und Karte zum Fenster hinzufügen
        add(suchPanel, BorderLayout.NORTH);
        add(map, BorderLayout.CENTER);

        setVisible(true);
    }
}