package GUI;

import Gestor.Gestor;
import Modelo.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class VentanaProductos extends JFrame {

    private final Gestor gestor;
    private JTextField txtCodigo,txtNombre,txtPrecio,txtAtributo;
    private JLabel lblAtributo;
    private JComboBox<CategoriaProducto> cmbCategoria;
    private JComboBox<String> cmbFiltro;
    private DefaultTableModel modelo;

    public VentanaProductos() {
        this(new Gestor());
    }

    public VentanaProductos(Gestor gestor) {
        this.gestor=gestor;
        initComponents();
        actualizarTabla();
    }

    private void initComponents() {
        setTitle("Gestion de productos");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(720,520);
        setLocationRelativeTo(null);

        JLabel titulo=new JLabel("GESTION DE PRODUCTOS",SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI",Font.BOLD,22));

        txtCodigo=new JTextField();
        txtNombre=new JTextField();
        txtPrecio=new JTextField();
        txtAtributo=new JTextField();
        cmbCategoria=new JComboBox<>(CategoriaProducto.values());
        cmbFiltro=new JComboBox<>(new String[]{"Todas","Plato","Bebida","Postre"});
        lblAtributo=new JLabel("Tiempo de preparacion (min):");

        JPanel campos=new JPanel(new GridLayout(4,4,8,8));
        campos.setBorder(BorderFactory.createTitledBorder("Datos del producto"));
        campos.add(new JLabel("Codigo:"));
        campos.add(txtCodigo);
        campos.add(new JLabel("Nombre:"));
        campos.add(txtNombre);
        campos.add(new JLabel("Precio:"));
        campos.add(txtPrecio);
        campos.add(new JLabel("Categoria:"));
        campos.add(cmbCategoria);
        campos.add(lblAtributo);
        campos.add(txtAtributo);
        campos.add(new JLabel("Mostrar categoria:"));
        campos.add(cmbFiltro);

        JButton btnAgregar=new JButton("Agregar");
        JButton btnLimpiar=new JButton("Limpiar");
        JButton btnVolver=new JButton("Volver");
        JPanel botones=new JPanel();
        botones.add(btnAgregar);
        botones.add(btnLimpiar);
        botones.add(btnVolver);

        modelo=new DefaultTableModel(new String[]{"Codigo","Nombre","Precio","Categoria","Detalle"},0) {
            @Override
            public boolean isCellEditable(int fila,int columna) {
                return false;
            }
        };
        JTable tabla=new JTable(modelo);
        JScrollPane scroll=new JScrollPane(tabla);

        cmbCategoria.addActionListener(e->actualizarAtributo());
        cmbFiltro.addActionListener(e->actualizarTabla());
        btnAgregar.addActionListener(e->agregarProducto());
        btnLimpiar.addActionListener(e->limpiarCampos());
        btnVolver.addActionListener(e->dispose());

        setLayout(new BorderLayout(8,8));
        add(titulo,BorderLayout.NORTH);
        JPanel superior=new JPanel(new BorderLayout(8,8));
        superior.setBorder(BorderFactory.createEmptyBorder(8,12,0,12));
        superior.add(campos,BorderLayout.CENTER);
        superior.add(botones,BorderLayout.SOUTH);
        add(superior,BorderLayout.CENTER);
        add(scroll,BorderLayout.SOUTH);
        scroll.setPreferredSize(new Dimension(680,210));

        actualizarAtributo();
    }

    private void actualizarAtributo() {
        CategoriaProducto categoria=(CategoriaProducto)cmbCategoria.getSelectedItem();
        if(categoria==CategoriaProducto.PLATO) {
            lblAtributo.setText("Tiempo preparacion (min):");
        } else if(categoria==CategoriaProducto.BEBIDA) {
            lblAtributo.setText("Tamaño (ml):");
        } else {
            lblAtributo.setText("Calorias:");
        }
    }

    private void agregarProducto() {
        try {
            String codigo=txtCodigo.getText().trim();
            String nombre=txtNombre.getText().trim();
            double precio=Double.parseDouble(txtPrecio.getText().trim());
            int atributo=Integer.parseInt(txtAtributo.getText().trim());
            CategoriaProducto categoria=(CategoriaProducto)cmbCategoria.getSelectedItem();

            Producto producto;
            if(categoria==CategoriaProducto.PLATO) {
                producto=new Plato(codigo,nombre,precio,atributo);
            } else if(categoria==CategoriaProducto.BEBIDA) {
                producto=new Bebida(codigo,nombre,precio,atributo);
            } else {
                producto=new Postre(codigo,nombre,precio,atributo);
            }

            gestor.agregarProducto(producto);
            actualizarTabla();
            limpiarCampos();
            JOptionPane.showMessageDialog(this,"Producto agregado correctamente");
        } catch(NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,"Ingrese un precio y atributo numericos validos");
        } catch(IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this,ex.getMessage());
        }
    }

    private void actualizarTabla() {
        if(modelo==null) {
            return;
        }
        modelo.setRowCount(0);
        String filtro=(String)cmbFiltro.getSelectedItem();
        for(Producto producto:gestor.getProductos()) {
            if(filtro==null || filtro.equals("Todas") || producto.getCategoria().toString().equals(filtro)) {
                modelo.addRow(new Object[]{
                    producto.getCodigo(),
                    producto.getNombre(),
                    String.format("L %.2f",producto.getPrecio()),
                    producto.getCategoria(),
                    producto.getDetalleEspecifico()
                });
            }
        }
    }

    private void limpiarCampos() {
        txtCodigo.setText("");
        txtNombre.setText("");
        txtPrecio.setText("");
        txtAtributo.setText("");
        txtCodigo.requestFocus();
    }
}
