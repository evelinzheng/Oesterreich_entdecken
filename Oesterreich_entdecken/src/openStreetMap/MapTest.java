package openStreetMap;

import javax.swing.JFrame;
import org.openstreetmap.gui.jmapviewer.JMapViewer;
import org.openstreetmap.gui.jmapviewer.Coordinate;
import org.openstreetmap.gui.jmapviewer.MapMarkerDot;
import javax.swing.JOptionPane;
import java.util.List;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import model.Ort;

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
    public MapTest(List<Ort> locations) {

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

        // Marker erstellen
        for (Ort ort : locations) {
            map.addMapMarker(new MapMarkerDot(
                ort.name(),
                new Coordinate(ort.latitude(), ort.longitude())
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

            for (Ort ort : locations) {
                if (ort.name().equalsIgnoreCase(suche)) {
                    map.setDisplayPosition(
                        new Coordinate(ort.latitude(), ort.longitude()), 12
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
                for (Ort ort : locations) {
                    Point marker = map.getMapPosition(
                        ort.latitude(), ort.longitude()
                    );

                    if (marker != null) {

                        double abstand = marker.distance(klick);

                        // Prüfen, ob Marker angeklickt wurde
                        if (abstand < 15) {

                            JOptionPane.showMessageDialog(
                                map,
                                ort.beschreibung(),
                                ort.name(),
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