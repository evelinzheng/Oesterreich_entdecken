package openStreetMap;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import org.openstreetmap.gui.jmapviewer.Coordinate;
import org.openstreetmap.gui.jmapviewer.JMapViewer;
import org.openstreetmap.gui.jmapviewer.MapMarkerDot;

import model.OrtKartenEintrag;

@SuppressWarnings("serial")
public class MapTest extends JFrame
{
	private final List<OrtKartenEintrag> orte;
	private final JMapViewer map;

	public MapTest(List<OrtKartenEintrag> orte)
	{
		this.orte = Collections.unmodifiableList(new ArrayList<>(orte));
		map = new JMapViewer();

		setTitle("OpenStreetMap - Österreich");
		setSize(900, 600);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);

		map.setDisplayPosition(new Coordinate(47.7, 13.8), 7);
		for (OrtKartenEintrag ort : this.orte)
		{
			map.addMapMarker(erstelleMarker(ort));
		}

		JPanel suchPanel = new JPanel();
		JTextField suchfeld = new JTextField(20);
		JButton suchButton = new JButton("Suchen");
		suchPanel.add(suchfeld);
		suchPanel.add(suchButton);
		suchButton.addActionListener(event -> sucheOrt(suchfeld.getText()));

		map.addMouseListener(new MouseAdapter()
		{
			@Override
			public void mouseClicked(MouseEvent event)
			{
				OrtKartenEintrag ort = findeMarker(event.getPoint());
				if (ort != null)
				{
					JOptionPane.showMessageDialog(
							map,
							erstellePopupText(ort),
							ort.getName(),
							JOptionPane.INFORMATION_MESSAGE);
				}
			}
		});

		add(suchPanel, BorderLayout.NORTH);
		add(map, BorderLayout.CENTER);
		setVisible(true);
	}

	private void sucheOrt(String suche)
	{
		String name = suche == null ? "" : suche.trim();
		for (OrtKartenEintrag ort : orte)
		{
			if (ort.getName() != null && ort.getName().equalsIgnoreCase(name))
			{
				map.setDisplayPosition(
						new Coordinate(ort.getBreitengrad(), ort.getLaengengrad()),
						12);
				return;
			}
		}

		JOptionPane.showMessageDialog(
				this,
				"Ort nicht gefunden!",
				"Suche",
				JOptionPane.WARNING_MESSAGE);
	}

	private OrtKartenEintrag findeMarker(Point klick)
	{
		OrtKartenEintrag naechsterOrt = null;
		double kleinsterAbstand = 15;
		for (OrtKartenEintrag ort : orte)
		{
			Point marker = map.getMapPosition(ort.getBreitengrad(), ort.getLaengengrad());
			if (marker != null)
			{
				double abstand = marker.distance(klick);
				if (abstand < kleinsterAbstand)
				{
					kleinsterAbstand = abstand;
					naechsterOrt = ort;
				}
			}
		}
		return naechsterOrt;
	}

	private static MapMarkerDot erstelleMarker(OrtKartenEintrag ort)
	{
		if (ort.getPinFarbe() != null)
		{
			try
			{
				MapMarkerDot marker = new MapMarkerDot(
						Color.decode(ort.getPinFarbe()),
						ort.getBreitengrad(),
						ort.getLaengengrad());
				marker.setName(ort.getName());
				return marker;
			}
			catch (NumberFormatException exception)
			{
				System.err.println("Ungültige Pin-Farbe für Ort \"" + ort.getName()
						+ "\"; Standardmarker wird verwendet.");
			}
		}
		return new MapMarkerDot(
				ort.getName(),
				new Coordinate(ort.getBreitengrad(), ort.getLaengengrad()));
	}

	static String erstellePopupText(OrtKartenEintrag ort)
	{
		StringBuilder text = new StringBuilder();
		text.append("Bundesland: ").append(anzeigeWert(ort.getBundesland())).append('\n');
		text.append("Kategorie: ").append(anzeigeWert(ort.getKategorie()));
		if (ort.getPinFarbe() != null && !ort.getPinFarbe().trim().isEmpty())
		{
			text.append(" (").append(ort.getPinFarbe().trim()).append(')');
		}
		text.append("\n\n").append(anzeigeWert(ort.getBeschreibung())).append("\n\n");
		text.append("Aktivitäten:\n");
		if (ort.getAktivitaeten().isEmpty())
		{
			text.append("Keine Aktivitäten hinterlegt.");
		}
		else
		{
			for (String aktivitaet : ort.getAktivitaeten())
			{
				text.append("- ").append(aktivitaet).append('\n');
			}
		}
		return text.toString().trim();
	}

	private static String anzeigeWert(String wert)
	{
		return wert == null || wert.trim().isEmpty() ? "Keine Angabe" : wert.trim();
	}
}
