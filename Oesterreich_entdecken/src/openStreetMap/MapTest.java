package openStreetMap;

import java.awt.BorderLayout;
import java.util.List;

import javax.swing.JFrame;

import model.OrtKartenEintrag;
import view.Kartenansicht;

/**
 * Compatibility window for callers that only need to display the map.
 */
@SuppressWarnings("serial")
public class MapTest extends JFrame
{
	public MapTest(List<OrtKartenEintrag> orte)
	{
		setTitle("OpenStreetMap - Österreich");
		setSize(900, 600);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setLocationRelativeTo(null);

		Kartenansicht kartenansicht = new Kartenansicht();
		kartenansicht.zeigeOrte(orte);
		add(kartenansicht, BorderLayout.CENTER);
		setVisible(true);
	}
}
