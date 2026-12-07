package com.aronixcompany.veteninaria;

import com.aronixcompany.veteninaria.Vista.VentanaPrincipal;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Clase Inicial de la ejecucion de la aplicacion
 * @author Aaron Cisneros Flores
 */
public class Inicio {

    /**
     * Metodo estatico main para la ejecucion de la aplicacion, no recibe ningun argumento
     */
    static void main() {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, """
                                                    Error: No se inicio correctamente la aplicación
                                                    """ + e.getMessage());
            }
            new VentanaPrincipal().setVisible(true);
        });
    }
}