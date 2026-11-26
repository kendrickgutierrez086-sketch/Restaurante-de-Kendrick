package GUI;

import Gestor.Gestor;
import javax.swing.*;
import java.awt.*;
import java.io.IOException;

public class VentanaAlmacen extends JFrame {

    private final Gestor gestor;
    private JLabel lblEstado;

    public VentanaAlmacen() {
        this(new Gestor());
    }

    public VentanaAlmacen(Gestor gestor) {
        this.gestor=gestor;
        initComponents();
    }

    private void initComponents() {
        setTitle("Almacenamiento de informacion");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(480,310);
        setLocationRelativeTo(null);

        JLabel titulo=new JLabel("ALMACENAMIENTO",SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI",Font.BOLD,22));
        JLabel texto=new JLabel("<html><center>Guarde o recupere el catalogo de productos<br>y los pedidos mediante archivos binarios.</center></html>",SwingConstants.CENTER);

        JButton btnGuardar=new JButton("Guardar informacion");
        JButton btnCargar=new JButton("Cargar informacion");
        JButton btnVolver=new JButton("Volver");
        lblEstado=new JLabel("Seleccione una operacion",SwingConstants.CENTER);

        JPanel botones=new JPanel(new GridLayout(3,1,8,8));
        botones.setBorder(BorderFactory.createEmptyBorder(8,100,8,100));
        botones.add(btnGuardar);
        botones.add(btnCargar);
        botones.add(btnVolver);

        btnGuardar.addActionListener(e->guardarDatos());
        btnCargar.addActionListener(e->cargarDatos());
        btnVolver.addActionListener(e->dispose());

        setLayout(new BorderLayout(8,8));
        JPanel centro=new JPanel(new BorderLayout(8,8));
        centro.add(texto,BorderLayout.NORTH);
        centro.add(botones,BorderLayout.CENTER);
        add(titulo,BorderLayout.NORTH);
        add(centro,BorderLayout.CENTER);
        add(lblEstado,BorderLayout.SOUTH);
    }

    private void guardarDatos() {
        try {
            gestor.guardarDatos();
            lblEstado.setText("Informacion guardada correctamente");
            JOptionPane.showMessageDialog(this,"Productos y pedidos guardados en la carpeta datos");
        } catch(IOException ex) {
            lblEstado.setText("Error al guardar la informacion");
            JOptionPane.showMessageDialog(this,"No se pudo guardar: "+ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cargarDatos() {
        try {
            gestor.cargarDatos();
            lblEstado.setText("Informacion recuperada correctamente");
            JOptionPane.showMessageDialog(this,"Se recuperaron "+gestor.getProductos().size()+" productos y "+gestor.getPedidos().size()+" pedidos");
        } catch(IOException ex) {
            lblEstado.setText("Error al cargar la informacion");
            JOptionPane.showMessageDialog(this,"No se pudo cargar: "+ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE);
        }
    }
}
