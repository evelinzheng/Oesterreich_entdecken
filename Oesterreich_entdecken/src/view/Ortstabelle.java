package view;

import java.awt.BorderLayout;
import java.util.List;
import java.util.stream.Collectors;

import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import model.OrtKartenEintrag;

@SuppressWarnings("serial")
public final class Ortstabelle extends JPanel
{
	private final DefaultTableModel modell;
	private final JTable tabelle;

	public Ortstabelle()
	{
		super(new BorderLayout());
		modell = new DefaultTableModel(new Object[] { "Ort", "Bundesland", "Kategorie", "Aktivitäten" }, 0)
		{
			@Override
			public boolean isCellEditable(int row, int column)
			{
				return false;
			}
		};
		tabelle = new JTable(modell);
		tabelle.setAutoCreateRowSorter(true);
		add(new JScrollPane(tabelle), BorderLayout.CENTER);
	}

	public void zeigeOrte(List<OrtKartenEintrag> orte)
	{
		modell.setRowCount(0);
		for (OrtKartenEintrag ort : orte)
		{
			modell.addRow(new Object[] {
					ort.getName(),
					ort.getBundesland(),
					ort.getKategorie(),
					ort.getAktivitaeten().stream().collect(Collectors.joining(", "))
			});
		}
	}
}
