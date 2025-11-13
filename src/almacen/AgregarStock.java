package almacen;


import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.border.EtchedBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import entidad.Producto;
import operacion.ArregloProducto;
import javax.swing.JScrollPane;
import javax.swing.JTable;


public class AgregarStock extends JDialog implements ActionListener {
	ArregloProducto ap = new ArregloProducto();

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JTextField txtStockActual;
	private JTextField txtStockMin;
	private JTextField txtStockMax;
	private JTextField txtNuevoStock;
	private JTextField txtDesc;
	private JButton btnAgregar;
	private JComboBox<Integer> comboBox;
	private JTable table;
	private DefaultTableModel tableModel;
	private JScrollPane scrollPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			AgregarStock dialog = new AgregarStock();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public AgregarStock() {
		setTitle("Agregar Stock");
		setBounds(100, 100, 563, 390);
		getContentPane().setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBorder(new EtchedBorder(EtchedBorder.LOWERED, null, null));
		panel.setBounds(10, 11, 297, 106);
		getContentPane().add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Descripcion: ");
		lblNewLabel.setBounds(10, 42, 88, 14);
		panel.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Codigo:");
		lblNewLabel_1.setBounds(10, 14, 46, 14);
		panel.add(lblNewLabel_1);
		
		JLabel lblNewLabel_5 = new JLabel("Nuevo Stock:");
		lblNewLabel_5.setBounds(10, 67, 88, 14);
		panel.add(lblNewLabel_5);
		
		txtNuevoStock = new JTextField();
		txtNuevoStock.setBounds(92, 64, 86, 20);
		panel.add(txtNuevoStock);
		txtNuevoStock.setColumns(10);
		
		txtDesc = new JTextField();
		txtDesc.setBounds(92, 39, 195, 20);
		panel.add(txtDesc);
		txtDesc.setColumns(10);
		
		comboBox = new JComboBox<Integer>();
		comboBox.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mostrarDatosProducto(); 
			}
		});
		comboBox.setBounds(92, 9, 88, 22);
		panel.add(comboBox);
		
		btnAgregar = new JButton("Agregar");
		btnAgregar.addActionListener(this);
		btnAgregar.setBounds(188, 63, 99, 23);
		panel.add(btnAgregar);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBorder(new EtchedBorder(EtchedBorder.LOWERED, null, null));
		panel_1.setBounds(330, 11, 201, 106);
		getContentPane().add(panel_1);
		panel_1.setLayout(null);
		
		txtStockMin = new JTextField();
		txtStockMin.setEditable(false);
		txtStockMin.setBounds(97, 64, 86, 20);
		panel_1.add(txtStockMin);
		txtStockMin.setColumns(10);
		
		txtStockMax = new JTextField();
		txtStockMax.setEditable(false);
		txtStockMax.setBounds(97, 36, 86, 20);
		panel_1.add(txtStockMax);
		txtStockMax.setColumns(10);
		
		txtStockActual = new JTextField();
		txtStockActual.setEditable(false);
		txtStockActual.setBounds(97, 8, 86, 20);
		panel_1.add(txtStockActual);
		txtStockActual.setColumns(10);
		
		JLabel lblNewLabel_2 = new JLabel("Stock Actual:");
		lblNewLabel_2.setBounds(10, 11, 88, 14);
		panel_1.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("Stock Minimo:");
		lblNewLabel_3.setBounds(10, 67, 105, 14);
		panel_1.add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("Stock Maximo: ");
		lblNewLabel_4.setBounds(10, 39, 88, 14);
		panel_1.add(lblNewLabel_4);
		
		// Configurar el modelo de la tabla
        tableModel = new DefaultTableModel(new Object[]{"Código", "Descripción"}, 0);
        table = new JTable(tableModel);
        scrollPane = new JScrollPane(table);
        scrollPane.setBounds(10, 128, 521, 212);
        getContentPane().add(scrollPane);
        
        cargarTabla();
		
		cargarProductos() ;
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnAgregar) {
            actionPerformedBtnAgregar(e);
        }
		
	}
	protected void actionPerformedBtnAgregar(ActionEvent e) {
	    try {
	        agregarStock();
	    } catch (NumberFormatException ex) {
	        mensaje("Ingrese un numero valido");
	    }
	}

	private void agregarStock() {
	    // Obtener el código del producto seleccionado
	    int codSeleccionado = (int) comboBox.getSelectedItem();

	    // Obtener el nuevo stock a agregar desde el campo de texto
	    int nuevoStock = Integer.parseInt(txtNuevoStock.getText().trim());

	    // Buscar el producto en el arreglo por su código
	    Producto productoSeleccionado = null;
	    for (int x = 0; x < ap.longitud(); x++) {
	        Producto prod = ap.obtener(x);
	        if (prod.getCodProd() == codSeleccionado) {
	            productoSeleccionado = prod;
	            break;
	        }
	    }

	    // Si se encuentra el producto
	    if (productoSeleccionado != null) {
	        // Verificar que el stock actual más el nuevo stock no supere el stock máximo
	        int stockActual = productoSeleccionado.getStockActual();
	        int stockMaximo = productoSeleccionado.getStockMax();

	        if (stockActual + nuevoStock > stockMaximo) {
	            mensaje("No se puede agregar el stock. Supera el stock máximo permitido.");
	        } else {
	            // Actualizar el stock actual
	            productoSeleccionado.setStockActual(stockActual + nuevoStock);
	            txtStockActual.setText(String.valueOf(productoSeleccionado.getStockActual()));
	            mensaje("Stock actualizado correctamente.");
	            ap.grabarProducto();
	            // Limpiar el campo de nuevo stock después de agregar
	            txtNuevoStock.setText("");
	            // Refrescar la tabla si es necesario
	            cargarTabla();
	        }
	    }
	}
	
	private void mostrarDatosProducto() {
	    // Obtener la descripción seleccionada en el comboBox
	    int codSeleccionado = (int) comboBox.getSelectedItem();
	    // Buscar el producto en el arreglo por su codigo
	    Producto productoSeleccionado = null;
	    for (int x = 0; x < ap.longitud(); x++) {
	        Producto prod = ap.obtener(x);
	        if (prod.getCodProd()==codSeleccionado) {
	            productoSeleccionado = prod;
	            break;
	        }
	    }
	
    // Si se encuentra el producto, muestra los datos en las cajas de texto
    if (productoSeleccionado != null) {
        txtDesc.setText(String.valueOf(productoSeleccionado.getDescProd()));
        txtStockActual.setText(String.valueOf(productoSeleccionado.getStockActual()));
        txtStockMin.setText(String.valueOf(productoSeleccionado.getStockMin()));
        txtStockMax.setText(String.valueOf(productoSeleccionado.getStockMax()));
    }
}
	
	private void cargarTabla() {
        // Limpiar el modelo para evitar duplicados
        tableModel.setRowCount(0); 
        
        // Cargar todos los productos en el modelo de la tabla
        for (int i = 0; i < ap.longitud(); i++) {
            Producto prod = ap.obtener(i);
            // Añadir cada producto como una fila en la tabla
            tableModel.addRow(new Object[]{
                prod.getCodProd(),
                prod.getDescProd(),
                prod.getStockActual(),
                prod.getStockMin(),
                prod.getStockMax()
            });
        }
    }
    void mensaje(String s) {
        JOptionPane.showMessageDialog(this, s);
    }

	private void cargarProductos() {
	    for (int i = 0; i < ap.longitud(); i++) {
	        Producto prod = ap.obtener(i);
	        comboBox.addItem(prod.getCodProd()); //Agregar los productos al comboBox
	    }
	}
}