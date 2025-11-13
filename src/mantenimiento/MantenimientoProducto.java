package mantenimiento;

import java.awt.BorderLayout;
import java.awt.event.ActionListener;
import javax.swing.table.DefaultTableModel;

import entidad.Producto;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JTable;

import operacion.ArregloProducto;
import javax.swing.JScrollPane;
import java.awt.event.ActionEvent;
import javax.swing.border.EtchedBorder;

public class MantenimientoProducto extends JDialog {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	ArregloProducto ap = new ArregloProducto();
    private final JPanel contentPanel = new JPanel();
    private JTextField txtCodigo;
    private JLabel lblNewLabel_1;
    private JLabel lblNewLabel_3;
    private JTextField txtPrecioUni;
    private JLabel lblNewLabel_4;
    private JLabel lblNewLabel_5;
    private JTextField txtStockMinimo;
    private JButton btnRegistrar;
    private JButton btnCancelar;
    private JTextField txtDescripcion;
    private JTextField txtStockMaximo;
    private JLabel lblNewLabel;
    private JLabel lblNewLabel_6;
    private JTextField txtStockActual;
    private JLabel lblNewLabel_7;
    private JTable tblTabla;
    // DECLARANDO EL MODELO
    DefaultTableModel modelo;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        try {
            MantenimientoProducto dialog = new MantenimientoProducto();
            dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
            dialog.setVisible(true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Create the dialog.
     */
    public MantenimientoProducto() {
        setTitle("Mantenimiento Producto");
        setBounds(100, 100, 543, 412);
        getContentPane().setLayout(new BorderLayout());
        contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
        getContentPane().add(contentPanel, BorderLayout.CENTER);
        
        btnRegistrar = new JButton("Registrar");
        btnRegistrar.setBounds(367, 6, 148, 23);
        btnRegistrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                actionPerformedBtnRegistrar(e);
            }
        });
        contentPanel.setLayout(null);
        contentPanel.add(btnRegistrar);
        
        btnCancelar = new JButton("Cancelar");
        btnCancelar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                actionPerformedBtnCancelar(e);
            }
        });
        btnCancelar.setBounds(367, 112, 148, 23);
        contentPanel.add(btnCancelar);
        
        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(10, 146, 505, 216);
        contentPanel.add(scrollPane);
        
        tblTabla = new JTable();
        tblTabla.setFillsViewportHeight(true);
        scrollPane.setViewportView(tblTabla);
        
        modelo = new DefaultTableModel();
        modelo.addColumn("Codigo");
        modelo.addColumn("Descripcion");
        modelo.addColumn("Precio Unit");
        modelo.addColumn("Stock Actual");
        modelo.addColumn("Stock Min.");
        modelo.addColumn("Stock Max.");
        
        tblTabla.setModel(modelo);
        
        JButton btnConsultar = new JButton("Consultar");
        btnConsultar.setBounds(367, 34, 148, 21);
        btnConsultar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                actionPerformedBtnConsultar(e);
            }
        });
        contentPanel.add(btnConsultar);
        
        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(367, 86, 148, 21);
        btnEliminar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                actionPerformedBtnEliminar(e);
            }
        });
        contentPanel.add(btnEliminar);
        
        JPanel panel = new JPanel();
        panel.setBounds(10, 8, 347, 129);
        panel.setBorder(new EtchedBorder(EtchedBorder.LOWERED, null, null));
        contentPanel.add(panel);
        panel.setLayout(null);
        
        lblNewLabel_5 = new JLabel("Stock Minimo:");
        lblNewLabel_5.setBounds(10, 89, 81, 14);
        panel.add(lblNewLabel_5);
        
        lblNewLabel_4 = new JLabel("Stock Actual:");
        lblNewLabel_4.setBounds(10, 64, 81, 14);
        panel.add(lblNewLabel_4);
        
        lblNewLabel_1 = new JLabel("Descripcion:");
        lblNewLabel_1.setBounds(10, 36, 90, 14);
        panel.add(lblNewLabel_1);
        
        lblNewLabel = new JLabel("Codigo:");
        lblNewLabel.setBounds(10, 11, 46, 14);
        panel.add(lblNewLabel);
        
        txtCodigo = new JTextField();
        txtCodigo.setBounds(95, 8, 66, 20);
        panel.add(txtCodigo);
        txtCodigo.setColumns(10);
        
        txtDescripcion = new JTextField();
        txtDescripcion.setBounds(95, 33, 240, 20);
        panel.add(txtDescripcion);
        txtDescripcion.setColumns(10);
        
        txtStockActual = new JTextField();
        txtStockActual.setEditable(false);
        txtStockActual.setBounds(95, 61, 66, 20);
        panel.add(txtStockActual);
        txtStockActual.setColumns(10);
        
        txtStockMinimo = new JTextField();
        txtStockMinimo.setBounds(95, 86, 66, 20);
        panel.add(txtStockMinimo);
        txtStockMinimo.setColumns(10);
        
        lblNewLabel_3 = new JLabel("Precio Unit:");
        lblNewLabel_3.setBounds(178, 64, 81, 14);
        panel.add(lblNewLabel_3);
        
        lblNewLabel_7 = new JLabel("S/.");
        lblNewLabel_7.setBounds(254, 64, 32, 14);
        panel.add(lblNewLabel_7);
        
        txtPrecioUni = new JTextField();
        txtPrecioUni.setBounds(269, 61, 66, 20);
        panel.add(txtPrecioUni);
        txtPrecioUni.setColumns(10);
        
        txtStockMaximo = new JTextField();
        txtStockMaximo.setBounds(269, 86, 66, 20);
        panel.add(txtStockMaximo);
        txtStockMaximo.setColumns(10);
        
        lblNewLabel_6 = new JLabel("Stock Maximo:");
        lblNewLabel_6.setBounds(178, 89, 93, 14);
        panel.add(lblNewLabel_6);
        
        JButton btnModificar = new JButton("Modificar");
        btnModificar.setBounds(367, 60, 148, 23);
        btnModificar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                actionPerformedBtnModificar(e);
            }
        });
        contentPanel.add(btnModificar);
        
        listar();
    }
    
    void listar() {
        modelo.setRowCount(0);
        for (int x = 0; x < ap.longitud(); x++) {
            Object misdatos[] = {
                ap.obtener(x).getCodProd(),
                ap.obtener(x).getDescProd(),
                ap.obtener(x).getPrecioUnit(),
                ap.obtener(x).getStockActual(),
                ap.obtener(x).getStockMin(),
                ap.obtener(x).getStockMax()
            };
            modelo.addRow(misdatos);
        }
    }
    
    void limpieza() {
        txtCodigo.setText("");
        txtDescripcion.setText("");
        txtPrecioUni.setText("");
        txtStockActual.setText("");
        txtStockMaximo.setText("");
        txtStockMinimo.setText("");
    }
    
    void adicionar() {
        try {
            Producto obj = ap.buscar(leerCodigo());
            // Validamos la Obj
            if (obj == null) {
                obj = new Producto(leerCodigo(), leerDescripcion(), leerPrecioUnitario(), leerStockActual(), leerStockMaximo(), leerStockMinimo());
                ap.Adicionar(obj);
                ap.grabarProducto();
                mensaje("Registrado Exitoso");
                listar();
                limpieza();
            } else {
                mensaje("Ya existe Codigo. INGRESE OTRO");
            }
            txtCodigo.setText("");
            txtCodigo.requestFocus();
        } catch (Exception c) {
            // Manejo de excepciones
        }
    }
    
    void consultar() {
        try {
            Producto obj = ap.buscar(leerCodigo());
            if (obj != null) {
                txtDescripcion.setText(obj.getDescProd());
                txtPrecioUni.setText(String.valueOf(obj.getPrecioUnit()));
                txtStockActual.setText(String.valueOf(obj.getStockActual()));
                txtStockMinimo.setText(String.valueOf(obj.getStockMin()));
                txtStockMaximo.setText(String.valueOf(obj.getStockMax()));
            } else {
                mensaje("Producto no encontrado.");
            }
        } catch (Exception c) {
            mensaje("Error al consultar: " + c.getMessage());
        }
    }
    
    void modificar() {
        try {
            Producto obj = ap.buscar(leerCodigo());
            if (obj != null) {
                obj.setDescProd(leerDescripcion());
                obj.setPrecioUnit(leerPrecioUnitario());
                obj.setStockActual(leerStockActual());
                obj.setStockMin(leerStockMinimo());
                obj.setStockMax(leerStockMaximo());
                ap.grabarProducto();
                mensaje("Producto modificado correctamente.");
                listar();
                limpieza();
            } else {
                mensaje("Producto no encontrado.");
            }
        } catch (Exception c) {
            mensaje("Error al modificar: " + c.getMessage());
        }
    }

    void eliminar() {
        int mensajito;
        mensajito = JOptionPane.showConfirmDialog(null,
                "Esta seguro de eliminar",
                "Aviso", JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
        
        Producto obj = ap.buscar(leerCodigo());
        if (mensajito == JOptionPane.YES_OPTION) { 	
            if (obj != null) {
                ap.eliminarProducto(obj);
                ap.grabarProducto();
                mensaje("Producto con codigo " + obj.getCodProd() + " se ha eliminado");
                listar(); 
                limpieza();
            } else {
                mensaje("No existe codigo a eliminar");
                limpieza();
            }		
        }
    }

    // Métodos que retornan valor (sin parámetros)
    int leerCodigo() {
        return Integer.parseInt(txtCodigo.getText().trim());
    }
    
    String leerDescripcion() {
        return txtDescripcion.getText().trim();
    }
    
    int leerStockActual() {
        return Integer.parseInt(txtStockActual.getText().trim());
    }
    
    int leerStockMinimo() {
        return Integer.parseInt(txtStockMinimo.getText().trim());
    }
    
    int leerStockMaximo() {
        return Integer.parseInt(txtStockMaximo.getText().trim());
    }
    
    
    double leerPrecioUnitario() {
        return Double.parseDouble(txtPrecioUni.getText().trim());
    }

    private void mensaje(String men) {
        JOptionPane.showMessageDialog(null, men); 
    }
    
    // Métodos de acción para los botones
    protected void actionPerformedBtnRegistrar(ActionEvent e) {
        adicionar();
    }

    protected void actionPerformedBtnConsultar(ActionEvent e) {
        consultar();
    }

    protected void actionPerformedBtnModificar(ActionEvent e) {
        modificar();
    }

    protected void actionPerformedBtnEliminar(ActionEvent e) {
        eliminar();
    }
    
    protected void actionPerformedBtnCancelar(ActionEvent e) {
        this.dispose();
    }
}
