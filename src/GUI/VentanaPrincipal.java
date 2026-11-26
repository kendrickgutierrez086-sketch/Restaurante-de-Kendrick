package GUI;

import Gestor.Gestor;
import javax.swing.*;
import java.awt.*;
import java.io.IOException;

public class VentanaPrincipal extends JFrame {

    private final Gestor gestor;

    public VentanaPrincipal() {
        this(new Gestor());
        cargarInformacion();
    }

    public VentanaPrincipal(Gestor gestor) {
        this.gestor=gestor;
        initComponents();
    }

    private void initComponents() {
        setTitle("Sistema de gestion de pedidos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(440,400);
        setLocationRelativeTo(null);

        JLabel titulo=new JLabel("GESTION DE PEDIDOS",SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI",Font.BOLD,24));
        JLabel subtitulo=new JLabel("Sistema de restaurante",SwingConstants.CENTER);

        JButton btnProductos=new JButton("Gestion de productos");
        JButton btnPedidos=new JButton("Crear pedido");
        JButton btnConsulta=new JButton("Consultar pedidos");
        JButton btnAlmacen=new JButton("Almacenamiento");
        JButton btnSalir=new JButton("Salir");

        JPanel botones=new JPanel(new GridLayout(5,1,8,8));
        botones.setBorder(BorderFactory.createEmptyBorder(15,90,20,90));
        botones.add(btnProductos);
        botones.add(btnPedidos);
        botones.add(btnConsulta);
        botones.add(btnAlmacen);
        botones.add(btnSalir);

        btnProductos.addActionListener(e->new VentanaProductos(gestor).setVisible(true));
        btnPedidos.addActionListener(e->new VentanaPedidos(gestor).setVisible(true));
        btnConsulta.addActionListener(e->new VentanaConsultas(gestor).setVisible(true));
        btnAlmacen.addActionListener(e->new VentanaAlmacen(gestor).setVisible(true));
        btnSalir.addActionListener(e->{
            int r=JOptionPane.showConfirmDialog(this,"Desea salir del sistema?","Salir",JOptionPane.YES_NO_OPTION);
            if(r==JOptionPane.YES_OPTION) {
                dispose();
            }
        });

        setLayout(new BorderLayout(5,5));
        JPanel encabezado=new JPanel(new GridLayout(2,1,3,3));
        encabezado.setBorder(BorderFactory.createEmptyBorder(18,10,5,10));
        encabezado.add(titulo);
        encabezado.add(subtitulo);
        add(encabezado,BorderLayout.NORTH);
        add(botones,BorderLayout.CENTER);
    }

    private void cargarInformacion() {
        try {
            gestor.cargarDatos();
        } catch(IOException ex) {
            JOptionPane.showMessageDialog(this,"No se pudieron recuperar los datos: "+ex.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(()->{
            Gestor gestor=new Gestor();
            try {
                gestor.cargarDatos();
            } catch(IOException ex) {
                JOptionPane.showMessageDialog(null,"No se pudieron cargar los datos: "+ex.getMessage());
            }
            new VentanaPrincipal(gestor).setVisible(true);
        });
    }
}
