package GUI;

import Gestor.Gestor;
import Modelo.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class VentanaPedidos extends JFrame {

    private final Gestor gestor;
    private JComboBox<Producto> cmbProductos;
    private JComboBox<ModalidadServicio> cmbModalidad;
    private JSpinner spCantidad;
    private DefaultTableModel modelo;
    private JLabel lblTotal;
    private Pedido pedidoActual;

    public VentanaPedidos() {
        this(new Gestor());
    }

    public VentanaPedidos(Gestor gestor) {
        this.gestor=gestor;
        initComponents();
        cargarProductos();
        nuevoPedido();
        cmbModalidad.addActionListener(e->{
            if(pedidoActual!=null && pedidoActual.getDetalles().isEmpty()) {
                pedidoActual=gestor.nuevoPedido((ModalidadServicio)cmbModalidad.getSelectedItem());
                actualizarTotal();
            }
        });
    }

    private void initComponents() {
        setTitle("Gestion de pedidos");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(740,500);
        setLocationRelativeTo(null);

        JLabel titulo=new JLabel("CREACION DE PEDIDOS",SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI",Font.BOLD,22));

        cmbProductos=new JComboBox<>();
        cmbModalidad=new JComboBox<>(ModalidadServicio.values());
        spCantidad=new JSpinner(new SpinnerNumberModel(1,1,100,1));

        JPanel seleccion=new JPanel(new GridLayout(2,4,8,8));
        seleccion.setBorder(BorderFactory.createTitledBorder("Seleccion de productos"));
        seleccion.add(new JLabel("Producto:"));
        seleccion.add(cmbProductos);
        seleccion.add(new JLabel("Cantidad:"));
        seleccion.add(spCantidad);
        seleccion.add(new JLabel("Modalidad:"));
        seleccion.add(cmbModalidad);

        JButton btnAgregar=new JButton("Agregar producto");
        JButton btnQuitar=new JButton("Quitar seleccionado");
        seleccion.add(btnAgregar);
        seleccion.add(btnQuitar);

        modelo=new DefaultTableModel(new String[]{"Codigo","Producto","Precio","Cantidad","Subtotal"},0) {
            @Override
            public boolean isCellEditable(int fila,int columna) {
                return false;
            }
        };
        JTable tabla=new JTable(modelo);
        JScrollPane scroll=new JScrollPane(tabla);

        lblTotal=new JLabel("Total: L 0.00");
        lblTotal.setFont(new Font("Segoe UI",Font.BOLD,18));
        JButton btnNuevo=new JButton("Nuevo pedido");
        JButton btnRegistrar=new JButton("Registrar pedido");
        JButton btnVolver=new JButton("Volver");

        JPanel inferior=new JPanel(new FlowLayout(FlowLayout.RIGHT));
        inferior.add(lblTotal);
        inferior.add(btnNuevo);
        inferior.add(btnRegistrar);
        inferior.add(btnVolver);

        btnAgregar.addActionListener(e->agregarProducto());
        btnQuitar.addActionListener(e->quitarProducto(tabla.getSelectedRow()));
        btnNuevo.addActionListener(e->nuevoPedido());
        btnRegistrar.addActionListener(e->registrarPedido());
        btnVolver.addActionListener(e->dispose());

        setLayout(new BorderLayout(8,8));
        add(titulo,BorderLayout.NORTH);
        JPanel centro=new JPanel(new BorderLayout(8,8));
        centro.setBorder(BorderFactory.createEmptyBorder(5,12,5,12));
        centro.add(seleccion,BorderLayout.NORTH);
        centro.add(scroll,BorderLayout.CENTER);
        add(centro,BorderLayout.CENTER);
        add(inferior,BorderLayout.SOUTH);
    }

    private void cargarProductos() {
        cmbProductos.removeAllItems();
        for(Producto producto:gestor.getProductos()) {
            cmbProductos.addItem(producto);
        }
    }

    private void nuevoPedido() {
        pedidoActual=gestor.nuevoPedido((ModalidadServicio)cmbModalidad.getSelectedItem());
        modelo.setRowCount(0);
        actualizarTotal();
    }

    private void agregarProducto() {
        try {
            Producto producto=(Producto)cmbProductos.getSelectedItem();
            if(producto==null) {
                JOptionPane.showMessageDialog(this,"Primero debe registrar productos");
                return;
            }
            pedidoActual.agregarProducto(producto,(Integer)spCantidad.getValue());
            actualizarDetalle();
        } catch(IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this,ex.getMessage());
        }
    }

    private void quitarProducto(int fila) {
        if(fila<0) {
            JOptionPane.showMessageDialog(this,"Seleccione un producto de la tabla");
            return;
        }
        pedidoActual.eliminarProducto(fila);
        actualizarDetalle();
    }

    private void actualizarDetalle() {
        modelo.setRowCount(0);
        for(DetallePedido detalle:pedidoActual.getDetalles()) {
            modelo.addRow(new Object[]{
                detalle.getProducto().getCodigo(),
                detalle.getProducto().getNombre(),
                String.format("L %.2f",detalle.getProducto().getPrecio()),
                detalle.getCantidad(),
                String.format("L %.2f",detalle.getSubtotal())
            });
        }
        actualizarTotal();
    }

    private void actualizarTotal() {
        lblTotal.setText(String.format("Total: L %.2f",pedidoActual.getTotal()));
    }

    private void registrarPedido() {
        try {
            if(pedidoActual.getDetalles().isEmpty()) {
                JOptionPane.showMessageDialog(this,"No se puede registrar un pedido sin productos");
                return;
            }
            gestor.registrarPedido(pedidoActual);
            JOptionPane.showMessageDialog(this,"Pedido #"+pedidoActual.getId()+" registrado correctamente");
            nuevoPedido();
        } catch(IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this,ex.getMessage());
        }
    }
}
