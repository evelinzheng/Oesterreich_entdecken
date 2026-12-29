package view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.List;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import model.OrtKartenEintrag;

@SuppressWarnings("serial")
public final class Hauptfenster extends JFrame
{
	public static final String ALLE_BUNDESLAENDER = "Alle Bundesländer";
	public static final String ALLE_KATEGORIEN = "Alle Kategorien";

	private final JTextField suchfeld = new JTextField(22);
	private final JComboBox<String> bundeslandAuswahl = new JComboBox<>();
	private final JComboBox<String> kategorieAuswahl = new JComboBox<>();
	private final JLabel status = new JLabel("Daten werden geladen …");
	private final Kartenansicht kartenansicht = new Kartenansicht();
	private Runnable suchaktion = () -> { };
	private Runnable filteraktion = () -> { };
	private Runnable verwaltungsaktion = () -> { };
	private boolean filterOptionenBereit;

	public Hauptfenster()
	{
		setTitle("Österreich entdecken");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(1200, 800);
		setLocationByPlatform(true);

		JButton suchen = new JButton("Suchen");
		suchen.addActionListener(event -> suchaktion.run());
		suchfeld.addActionListener(event -> suchaktion.run());
		bundeslandAuswahl.addActionListener(event -> filtereOrteWennBereit());
		kategorieAuswahl.addActionListener(event -> filtereOrteWennBereit());

		JButton verwaltung = new JButton("⚙");
		verwaltung.setToolTipText("Ortsverwaltung öffnen");
		verwaltung.getAccessibleContext().setAccessibleName("Ortsverwaltung öffnen");
		verwaltung.addActionListener(event -> verwaltungsaktion.run());

		JPanel werkzeugleiste = new JPanel(new FlowLayout(FlowLayout.LEADING));
		werkzeugleiste.add(new JLabel("Ort suchen:"));
		werkzeugleiste.add(suchfeld);
		werkzeugleiste.add(suchen);
		werkzeugleiste.add(new JLabel("Bundesland:"));
		werkzeugleiste.add(bundeslandAuswahl);
		werkzeugleiste.add(new JLabel("Kategorie:"));
		werkzeugleiste.add(kategorieAuswahl);
		werkzeugleiste.add(verwaltung);

		add(werkzeugleiste, BorderLayout.NORTH);
		add(kartenansicht, BorderLayout.CENTER);
		JPanel statusleiste = new JPanel(new FlowLayout(FlowLayout.LEADING));
		statusleiste.add(status);
		add(statusleiste, BorderLayout.SOUTH);
	}

	public void setSuchaktion(Runnable suchaktion)
	{
		this.suchaktion = suchaktion;
	}

	public void setFilteraktion(Runnable filteraktion)
	{
		this.filteraktion = filteraktion;
	}

	public void setVerwaltungsaktion(Runnable verwaltungsaktion)
	{
		this.verwaltungsaktion = verwaltungsaktion;
	}

	public void setFilterOptionen(List<String> bundeslaender, List<String> kategorien)
	{
		DefaultComboBoxModel<String> bundeslandModell = new DefaultComboBoxModel<>();
		bundeslandModell.addElement(ALLE_BUNDESLAENDER);
		for (String bundesland : bundeslaender)
		{
			bundeslandModell.addElement(bundesland);
		}
		bundeslandAuswahl.setModel(bundeslandModell);

		DefaultComboBoxModel<String> kategorieModell = new DefaultComboBoxModel<>();
		kategorieModell.addElement(ALLE_KATEGORIEN);
		for (String kategorie : kategorien)
		{
			kategorieModell.addElement(kategorie);
		}
		kategorieAuswahl.setModel(kategorieModell);
		filterOptionenBereit = true;
	}

	private void filtereOrteWennBereit()
	{
		if (filterOptionenBereit)
		{
			filteraktion.run();
		}
	}

	public String getSuchbegriff()
	{
		return suchfeld.getText();
	}

	public String getBundeslandFilter()
	{
		String bundesland = (String) bundeslandAuswahl.getSelectedItem();
		return ALLE_BUNDESLAENDER.equals(bundesland) ? null : bundesland;
	}

	public String getKategorieFilter()
	{
		String kategorie = (String) kategorieAuswahl.getSelectedItem();
		return ALLE_KATEGORIEN.equals(kategorie) ? null : kategorie;
	}

	public void zeigeOrte(List<OrtKartenEintrag> orte)
	{
		kartenansicht.zeigeOrte(orte);
		status.setText(orte.size() + (orte.size() == 1 ? " Ort gefunden" : " Orte gefunden"));
	}

	public void zeigeFehler(String meldung)
	{
		JOptionPane.showMessageDialog(this, meldung, "Fehler", JOptionPane.ERROR_MESSAGE);
	}
}
