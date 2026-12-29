package view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.List;

import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import model.OrtKartenEintrag;

@SuppressWarnings("serial")
public final class Verwaltung extends JDialog
{
	public Verwaltung(JFrame owner, List<OrtKartenEintrag> orte)
	{
		super(owner, "Ortsverwaltung", false);
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		setSize(850, 500);
		setLocationRelativeTo(owner);

		Ortstabelle ortstabelle = new Ortstabelle();
		ortstabelle.zeigeOrte(orte);
		add(ortstabelle, BorderLayout.CENTER);

		JPanel statusleiste = new JPanel(new FlowLayout(FlowLayout.LEADING));
		statusleiste.add(new JLabel(orte.size() + " aktive Orte"));
		add(statusleiste, BorderLayout.SOUTH);
	}
}
