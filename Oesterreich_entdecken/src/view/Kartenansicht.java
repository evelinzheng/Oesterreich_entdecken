package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javax.swing.JOptionPane;
import javax.swing.JPanel;

import org.openstreetmap.gui.jmapviewer.Coordinate;
import org.openstreetmap.gui.jmapviewer.JMapViewer;
import org.openstreetmap.gui.jmapviewer.MapMarkerDot;

import model.OrtKartenEintrag;

@SuppressWarnings("serial")
public final class Kartenansicht extends JPanel
{
	private final JMapViewer map;
	private List<OrtKartenEintrag> orte = Collections.emptyList();

	public Kartenansicht()
	{
		super(new BorderLayout());
		map = new JMapViewer();
		map.setDisplayPosition(new Coordinate(47.7, 13.8), 7);
		map.addMouseListener(new MouseAdapter()
		{
			@Override
			public void mouseClicked(MouseEvent event)
			{
				OrtKartenEintrag ort = findeMarker(event.getPoint());
				if (ort != null)
				{
					JOptionPane.showMessageDialog(
							Kartenansicht.this,
							erstellePopupText(ort),
							ort.getName(),
							JOptionPane.INFORMATION_MESSAGE);
				}
			}
		});
		add(map, BorderLayout.CENTER);
	}

	public void zeigeOrte(List<OrtKartenEintrag> neueOrte)
	{
		orte = Collections.unmodifiableList(new ArrayList<>(neueOrte));
		map.removeAllMapMarkers();
		for (OrtKartenEintrag ort : orte)
		{
			map.addMapMarker(erstelleMarker(ort));
		}
		map.repaint();
	}

	public void zentriereOrt(OrtKartenEintrag ort)
	{
		map.setDisplayPosition(
				new Coordinate(ort.getBreitengrad(), ort.getLaengengrad()),
				12);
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

	private static String erstellePopupText(OrtKartenEintrag ort)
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
