package openStreetMap;

import java.io.IOException;
import java.sql.SQLException;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import Datenbank.DbController;
import model.DataModel;

/****************************************************************************************************
 * 
 * TODO (lösche TODO und füge hier deinen Kommentar ein!)
 *
 * @author Evelin Zheng
 * @version 1.0
 *
 ****************************************************************************************************
 */

//---------------------------------------------------------------------------------------------------
public class _Main_openStreetMap
{
    public static void main(String[] args) {

        System.setProperty(
            "http.agent",
            "OpenStreetMapEclipseDemo/1.0"
        );

        SwingUtilities.invokeLater(() -> {
            try (DbController database = new DbController()) {
                DataModel dataModel = new DataModel(database);
                new MapTest(dataModel.tOrt().selectActive());
            } catch (IOException | SQLException exception) {
                JOptionPane.showMessageDialog(
                    null,
                    "Die Datenbank konnte nicht geladen werden: " + exception.getMessage(),
                    "Datenbankfehler",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        });
    }
}
