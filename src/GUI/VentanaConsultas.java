package GUI;

import Gestor.Gestor;
import Modelo.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.format.DateTimeFormatter;

public class VentanaConsultas extends JFrame {

    private final Gestor gestor;
    private DefaultTableModel modelo;
    private JTable tabla;
    private JComboBox<EstadoPedido> cmbEstado;
    private JTextArea txtDetalle;

    public VentanaConsultas() {
        this(new Gestor());
    }

    public VentanaConsultas(Gestor gestor) {
        this.gestor=gestor;
        initComponents();
        actualizarTabla();
    }

    private void initComponents() {
        setTitle("Consulta de pedidos");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(850,540);
        setLocationRelativeTo(null);

        JLabel titulo=new JLabel("CONSULTA DE PEDIDOS",SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI",Font.BOLD,22));

        modelo=new DefaultTableModel(new String[]{"ID","Fecha","Modalidad","Estado","Total"},0) {
            @Override
            public boolean isCellEditable(int fila,int columna) {
                return false;
            }
        };
        tabla=new JTable(modelo);
        JScrollPane scroll=new JScrollPane(tabla);

        txtDetalle=new JTextArea(7,30);
        txtDetalle.setEditable(false);
        JScrollPane detalleScroll=new JScrollPane(txtDetalle);
        detalleScroll.setBorder(BorderFactory.createTitledBorder("Detalle del pedido"));

        cmbEstado=new JComboBox<>(EstadoPedido.values());
        JButton btnCambiar=new JButton("Actualizar estado");
        JButton btnActualizar=new JButton("Actualizar lista");
        JButton btnVolver=new JButton("Volver");

        JPanel acciones=new JPanel();
        acciones.add(new JLabel("Nuevo estado:"));
        acciones.add(cmbEstado);
        acciones.add(btnCambiar);
        acciones.add(btnActualizar);
        acciones.add(btnVolver);

        btnCambiar.addActionListener(e->cambiarEstado());
        btnActualizar.addActionListener(e->actualizarTabla());
        btnVolver.addActionListener(e->dispose());
        tabla.getSelectionModel().addListSelectionListener(e->{
            if(!e.getValueIsAdjusting()) {
                mostrarDetalle();
            }
        });

        setLayout(new BorderLayout(8,8));
        add(titulo,BorderLayout.NORTH);
        JPanel centro=new JPanel(new BorderLayout(8,8));
        centro.setBorder(BorderFactory.createEmptyBorder(5,12,5,12));
        centro.add(scroll,BorderLayout.CENTER);
        centro.add(detalleScroll,BorderLayout.SOUTH);
        add(centro,BorderLayout.CENTER);
        add(acciones,BorderLayout.SOUTH);
    }

    private void actualizarTabla() {
        modelo.setRowCount(0);
        DateTimeFormatter formato=DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        for(Pedido pedido:gestor.getPedidos()) {
            modelo.addRow(new Object[]{
                pedido.getId(),
                pedido.getFecha().format(formato),
                pedido.getModalidad(),
                pedido.getEstado(),
                String.format("L %.2f",pedido.getTotal())
            });
        }
        txtDetalle.setText("");
    }

    private void mostrarDetalle() {
        int fila=tabla.getSelectedRow();
        if(fila<0) {
            txtDetalle.setText("");
            return;
        }
        Pedido pedido=gestor.getPedidos().get(tabla.convertRowIndexToModel(fila));
        StringBuilder texto=new StringBuilder();
        texto.append("Pedido #").append(pedido.getId()).append("\n");
        for(DetallePedido detalle:pedido.getDetalles()) {
            texto.append(detalle.getCantidad()).append(" x ")
                .append(detalle.getProducto().getNombre())
                .append(" - L ")
                .append(String.format("%.2f",detalle.getSubtotal()))
                .append("\n");
        }
        texto.append("\nTotal: L ").append(String.format("%.2f",pedido.getTotal()));
        txtDetalle.setText(texto.toString());
        cmbEstado.setSelectedItem(pedido.getEstado());
    }

    private void cambiarEstado() {
        int fila=tabla.getSelectedRow();
        if(fila<0) {
            JOptionPane.showMessageDialog(this,"Seleccione un pedido");
            return;
        }
        try {
            Pedido pedido=gestor.getPedidos().get(tabla.convertRowIndexToModel(fila));
            gestor.cambiarEstado(pedido.getId(),(EstadoPedido)cmbEstado.getSelectedItem());
            actualizarTabla();
            JOptionPane.showMessageDialog(this,"Estado actualizado correctamente");
        } catch(IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this,ex.getMessage());
        }
    }
}
