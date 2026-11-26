package restaurante_kjgm;

import GUI.VentanaPrincipal;
import Gestor.Gestor;
import javax.swing.SwingUtilities;
import javax.swing.JOptionPane;
import java.io.IOException;

public class Restaurante_KJGM {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(()->{
            Gestor gestor=new Gestor();
            try {
                gestor.cargarDatos();
            } catch(IOException ex) {
                JOptionPane.showMessageDialog(null,"No se pudieron recuperar los datos: "+ex.getMessage());
            }
            new VentanaPrincipal(gestor).setVisible(true);
        });
    }
}
