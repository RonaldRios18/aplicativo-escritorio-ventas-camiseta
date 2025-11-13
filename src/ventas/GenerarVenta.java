package ventas;

import operacion.*;
import entidad.*;


import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionListener;
//importamos para la fecha de hoy
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JTextPane;
import javax.swing.JScrollPane;
import javax.swing.border.EtchedBorder;
import javax.swing.table.DefaultTableModel;

import java.awt.Color;
import java.awt.SystemColor;
import com.jgoodies.forms.factories.DefaultComponentFactory;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.JFormattedTextField;
import javax.swing.JTable;
import java.awt.event.ActionEvent;

public class GenerarVenta extends JDialog implements ActionListener  {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	//Creamos Objetos necesarios para esta ventana
	Arreglo_Cliente ac = new Arreglo_Cliente();
	ArregloProducto ap = new ArregloProducto();
	Arreglo_Venta av = new Arreglo_Venta();
	Arreglo_DetalleVenta adv = new Arreglo_DetalleVenta();
	//Creamos una variable estatica para la generacion de un cod automatico
	private int ultimoCodigoVenta = av.codigoAutomatico();

	private final JPanel contentPanel = new JPanel();
	private JLabel lblNewLabel;
	private JTextField txtNombCli;
	private JLabel lblNewLabel_1;
	private JTextField txtPrecioUnit;
	private JLabel lblNewLabel_2;
	private JComboBox comboBox;
	private JButton btnGenerarBoleta;
	private JButton btnNuevaBoleta;
	private JLabel lblNewLabel_3;
	private JTextField txtCodCli;
	private JTextField txtApeCli;
	private JTextField txtCodProd;
	private JTextField txtCant;
	private JTextField txtStockDisp;
	private JTextField txtSubTotal;
	private JTextField txtCodBoleta;
	private JTextField txtFechaVenta;
	private JTextField txtCodEmp;
	private JTable table;
	private JComboBox cboTalla;
	private JTextField txtTotalBoleta;
	private JButton btnAgregarABoleta;
	private JButton btnConsultar;
	private JButton btnLimpiar;
	private JButton btnQuitarDeBoleta;
	private JButton btnCalcularImporte;
	private JButton btnNuevoProd;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			GenerarVenta dialog = new GenerarVenta();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public GenerarVenta() {
		setTitle("Generar Venta");
		setBounds(100, 100, 748, 547);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		
		btnGenerarBoleta = new JButton("Generar Boleta");
		btnGenerarBoleta.addActionListener(this);
		btnGenerarBoleta.setBounds(551, 197, 171, 23);
		contentPanel.add(btnGenerarBoleta);
		
		btnNuevaBoleta = new JButton("Nueva Boleta");
		btnNuevaBoleta.addActionListener(this);
		btnNuevaBoleta.setBounds(551, 231, 171, 23);
		contentPanel.add(btnNuevaBoleta);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 265, 712, 199);
		contentPanel.add(scrollPane);
		
		table = new JTable();
		scrollPane.setViewportView(table);
		
		JLabel lblNewLabel_5 = new JLabel("Cliente");
		lblNewLabel_5.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblNewLabel_5.setBounds(10, 11, 46, 14);
		contentPanel.add(lblNewLabel_5);
		
		JPanel panel = new JPanel();
		panel.setBorder(new EtchedBorder(EtchedBorder.LOWERED, null, null));
		panel.setBounds(10, 25, 531, 68);
		contentPanel.add(panel);
		panel.setLayout(null);
		
		lblNewLabel_3 = new JLabel("Codigo:");
		lblNewLabel_3.setBounds(10, 33, 71, 14);
		panel.add(lblNewLabel_3);
		
		txtCodCli = new JTextField();
		txtCodCli.setBounds(83, 30, 80, 20);
		panel.add(txtCodCli);
		txtCodCli.setColumns(10);
		
		JLabel lblNewLabel_4 = new JLabel("Nombres:");
		lblNewLabel_4.setBounds(10, 8, 114, 14);
		panel.add(lblNewLabel_4);
		
		txtNombCli = new JTextField();
		txtNombCli.setBounds(83, 5, 132, 20);
		panel.add(txtNombCli);
		txtNombCli.setEditable(false);
		txtNombCli.setColumns(10);
		
		JLabel lblNewLabel_6 = new JLabel("Apellidos:");
		lblNewLabel_6.setBounds(242, 8, 62, 14);
		panel.add(lblNewLabel_6);
		
		txtApeCli = new JTextField();
		txtApeCli.setEditable(false);
		txtApeCli.setColumns(10);
		txtApeCli.setBounds(314, 5, 207, 20);
		panel.add(txtApeCli);
		
		btnConsultar = new JButton("Consultar");
		btnConsultar.addActionListener(this);	
		btnConsultar.setBounds(275, 29, 89, 23);
		panel.add(btnConsultar);
		
		btnLimpiar = new JButton("Limpiar");
		btnLimpiar.addActionListener(this);
		btnLimpiar.setBounds(374, 29, 89, 23);
		panel.add(btnLimpiar);
		
		JLabel lblNewLabel_7 = new JLabel("Producto:");
		lblNewLabel_7.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblNewLabel_7.setBounds(10, 104, 96, 14);
		contentPanel.add(lblNewLabel_7);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBorder(new EtchedBorder(EtchedBorder.LOWERED, null, null));
		panel_1.setBounds(10, 122, 531, 132);
		contentPanel.add(panel_1);
		panel_1.setLayout(null);
		
		lblNewLabel_2 = new JLabel("Descripcion:");
		lblNewLabel_2.setBounds(10, 11, 80, 14);
		panel_1.add(lblNewLabel_2);
		
		txtPrecioUnit = new JTextField();
		txtPrecioUnit.setEditable(false);
		txtPrecioUnit.setBounds(286, 58, 86, 20);
		panel_1.add(txtPrecioUnit);
		txtPrecioUnit.setColumns(10);
		
		lblNewLabel = new JLabel("Precio(S/.)");
		lblNewLabel.setBounds(184, 61, 70, 14);
		panel_1.add(lblNewLabel);
		
		comboBox = new JComboBox();
		comboBox.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mostrarDatosProducto();
			}
		});
		comboBox.setBounds(90, 7, 282, 22);
		panel_1.add(comboBox);
		
		JLabel lblNewLabel_8 = new JLabel("Stock Disponible:");
		lblNewLabel_8.setBounds(184, 36, 105, 14);
		panel_1.add(lblNewLabel_8);
		
		JLabel lblNewLabel_9 = new JLabel("Codigo:");
		lblNewLabel_9.setBounds(10, 36, 59, 14);
		panel_1.add(lblNewLabel_9);
		
		txtCodProd = new JTextField();
		txtCodProd.setEditable(false);
		txtCodProd.setBounds(90, 33, 80, 20);
		panel_1.add(txtCodProd);
		txtCodProd.setColumns(10);
		
		JLabel lblNewLabel_10 = new JLabel("Talla:");
		lblNewLabel_10.setBounds(389, 11, 46, 14);
		panel_1.add(lblNewLabel_10);
		
		cboTalla = new JComboBox(); // Cambiar esta línea
		cboTalla.setModel(new DefaultComboBoxModel(new String[] {"S", "M", "L", "XL", "XXL"}));
		cboTalla.setBounds(434, 7, 87, 22);
		panel_1.add(cboTalla);
		
		lblNewLabel_1 = new JLabel("Cantidad:");
		lblNewLabel_1.setBounds(10, 61, 75, 14);
		panel_1.add(lblNewLabel_1);
		
		txtCant = new JTextField();
		txtCant.setBounds(90, 58, 80, 20);
		panel_1.add(txtCant);
		txtCant.setColumns(10);
		
		txtStockDisp = new JTextField();
		txtStockDisp.setEditable(false);
		txtStockDisp.setBounds(286, 33, 86, 20);
		panel_1.add(txtStockDisp);
		txtStockDisp.setColumns(10);
		
		btnAgregarABoleta = new JButton("Agregar a Boleta");
		btnAgregarABoleta.addActionListener(this);
		btnAgregarABoleta.setBounds(10, 86, 160, 23);
		panel_1.add(btnAgregarABoleta);
		
		btnQuitarDeBoleta = new JButton("Quitar");
		btnQuitarDeBoleta.addActionListener(this);
		btnQuitarDeBoleta.setBounds(184, 86, 188, 23);
		panel_1.add(btnQuitarDeBoleta);
		
		txtSubTotal = new JTextField();
		txtSubTotal.setEditable(false);
		txtSubTotal.setBounds(389, 58, 132, 20);
		panel_1.add(txtSubTotal);
		txtSubTotal.setColumns(10);
		
		btnCalcularImporte = new JButton("Calcular Importe");
		btnCalcularImporte.addActionListener(this);
		btnCalcularImporte.setBounds(388, 32, 133, 23);
		panel_1.add(btnCalcularImporte);
		
		btnNuevoProd = new JButton("Nuevo");
		btnNuevoProd.addActionListener(this);
		btnNuevoProd.setBounds(389, 86, 132, 23);
		panel_1.add(btnNuevoProd);
		
		JLabel lblNewLabel_11 = new JLabel("Codigo de Boleta");
		lblNewLabel_11.setBounds(562, 33, 119, 14);
		contentPanel.add(lblNewLabel_11);
		
		JPanel panel_2 = new JPanel();
		panel_2.setBorder(new EtchedBorder(EtchedBorder.LOWERED, null, null));
		panel_2.setBounds(551, 25, 171, 163);
		contentPanel.add(panel_2);
		panel_2.setLayout(null);
		
		txtCodBoleta = new JTextField();
		txtCodBoleta.setText(""+av.codigoAutomatico());
		txtCodBoleta.setEditable(false);
		txtCodBoleta.setBounds(10, 24, 151, 20);
		panel_2.add(txtCodBoleta);
		txtCodBoleta.setColumns(10);
		
		
		JLabel lblNewLabel_12 = new JLabel("Fecha de Venta:");
		lblNewLabel_12.setBounds(10, 55, 111, 14);
		panel_2.add(lblNewLabel_12);
		
		txtFechaVenta = new JTextField();
		txtFechaVenta.setEditable(false);
		txtFechaVenta.setBounds(10, 70, 151, 20);
		panel_2.add(txtFechaVenta);
		txtFechaVenta.setColumns(10);
		
		
		JLabel lblNewLabel_13 = new JLabel("Codigo de Empleado:");
		lblNewLabel_13.setBounds(10, 101, 151, 14);
		panel_2.add(lblNewLabel_13);
		
		txtCodEmp = new JTextField();
		txtCodEmp.setBounds(10, 116, 151, 20);
		panel_2.add(txtCodEmp);
		txtCodEmp.setColumns(10);
		
		DefaultTableModel model = new DefaultTableModel();
		table.setModel(model);
		
		txtTotalBoleta = new JTextField();
		txtTotalBoleta.setEditable(false);
		txtTotalBoleta.setBounds(603, 475, 119, 22);
		contentPanel.add(txtTotalBoleta);
		txtTotalBoleta.setColumns(10);
		
		obtenerFechaActual(null);
		
		JLabel lblNewLabel_14 = new JLabel("TOTAL:");
		lblNewLabel_14.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblNewLabel_14.setBounds(534, 477, 64, 14);
		contentPanel.add(lblNewLabel_14);
		model.addColumn("Código Prod.");
		model.addColumn("Descripción");
		model.addColumn("Talla");
		model.addColumn("Cantidad");
		model.addColumn("Precio Unitario");
		model.addColumn("SubTotal");
		
		// Ajusta el ancho de las columnas
		table.getColumnModel().getColumn(0).setPreferredWidth(60);  // Código
		table.getColumnModel().getColumn(1).setPreferredWidth(235); // Descripción
		table.getColumnModel().getColumn(2).setPreferredWidth(25); //talla
		table.getColumnModel().getColumn(2).setPreferredWidth(45);  // Cantidad
		table.getColumnModel().getColumn(3).setPreferredWidth(90); // Precio Unitario
		table.getColumnModel().getColumn(4).setPreferredWidth(90); // Total
		
		//ComboBox con descripciones de los productos
		 cargarProductos();
		
		
	}
	
	 
	    //BOTONES
	    protected void actionPerformedBtnAgregarABoleta(ActionEvent e) {
	    	// Primero, lee la cantidad y el stock disponible
	        int cantidadIngresada = leerCantidad();
	        int stockDisponible = Integer.parseInt(txtStockDisp.getText());

	        // Comprobamos si la cantidad ingresada es mayor que el stock disponible
	        if (cantidadIngresada > stockDisponible) {
	            mensaje("No se puede agregar producto. Stock disponible es insuficiente.");
	            return; // Salimos del método si no se puede agregar
	        }
	     // Actualizar la cantidad de stock disponible
	        int nuevoStock = stockDisponible - cantidadIngresada; 
	        txtStockDisp.setText(String.valueOf(nuevoStock));
	        
	    	DetalleVenta detalle = crearDetalleVenta();
		      agregarDetalleAListaYActualizarTabla(detalle);
		      actualizarTotalBoleta();
		      limpiarCampos();
	    }

	    protected void actionPerformedBtnConsultar(ActionEvent e) {
	        consultar();
	    }

	    protected void actionPerformedBtnLimpiar(ActionEvent e) {
	        limpiar();
	    }

	    protected void actionPerformedBtnQuitarDeBoleta(ActionEvent e) {
			quitarUltimoDetalle();
	    }
	    protected void actionPerformedBtnCalcularImporte(ActionEvent e) {
	    	calcularImporte();
	    }
	    protected void actionPerformedBtnNuevoProd(ActionEvent e) {
	    	limpiarCampos();
	    }
	    protected void actionPerformedBtnGenerarBoleta(ActionEvent e) {
	    	generarBoleta();
	    }
	    protected void actionPerformedBtnNuevaBoleta(ActionEvent e) {
	    	limpiarTodosLosCampos();
	    	
	    }
	    
	
	

	public void setLocationRelativeTo(ActionListener actionListener) {
		
		
	}
	
	//METODOS PARA CLIENTE
	void consultar() { 	
	        try {
	            Cliente obj = ac.buscar(leerCodigoCli());
	            if (obj != null) {
	                txtNombCli.setText(obj.getNombCli());
	                txtApeCli.setText(obj.getApeCli());
	            } else {
	                mensaje("Cliente no encontrado.");
	            }
	        } catch (Exception c) {
	            mensaje(c.getMessage()+" no es un codigo valido");
	        }
	    }
	void limpiar() {
		txtNombCli.setText("");
		txtApeCli.setText("");
	    txtCodCli.setText("");
	    txtCodCli.requestFocusInWindow();
	}

//----> METODOS PARA PRODUCTO ------------------------------------------------------------
// Importar los productos al comboBox desde el arrayList
private void cargarProductos() {
    for (int i = 0; i < ap.longitud(); i++) {
        Producto prod = ap.obtener(i);
        comboBox.addItem(prod.getDescProd()); //Agregar los productos al comboBox
    }
}
//Obtener los datos de un prod mediante un ComboBox
private void mostrarDatosProducto() {
    // Obtener la descripción seleccionada en el comboBox
    String descripcionSeleccionada = comboBox.getSelectedItem().toString();
    // Buscar el producto en el arreglo por su descripción
    Producto productoSeleccionado = null;
    for (int x = 0; x < ap.longitud(); x++) {
        Producto prod = ap.obtener(x);
        if (prod.getDescProd().equals(descripcionSeleccionada)) {
            productoSeleccionado = prod;
            break;
        }
    }
    // Si se encuentra el producto, muestra los datos en las cajas de texto
    if (productoSeleccionado != null) {
        txtCodProd.setText(String.valueOf(productoSeleccionado.getCodProd()));
        txtCant.setText("1");  // Se inicializa con 1 por defecto
        txtStockDisp.setText(String.valueOf(productoSeleccionado.getStockActual()));
        txtPrecioUnit.setText(String.valueOf(productoSeleccionado.getPrecioUnit()));
    }
}
//Calcular el Importe de un tipo de producto
private void calcularImporte() {
    try {
        // Obtener los valores de cantidad y precio unitario
        int cantidad = leerCantidad();
        double precioUnitario = leerPrecio();

        // Realizar la multiplicación para obtener el subtotal
        double subTotal = cantidad * precioUnitario;

        // Mostrar el resultado en la caja de texto txtSubTotal
        txtSubTotal.setText(String.valueOf(subTotal));
    } catch (NumberFormatException e) {
        // Controlar que los valores no sean números válidos
        mensaje("Error: Ingrese una cantidad válida");
    }
}
//Metodos para el funcionamiento del boton Agregar a Boleta
//  Método para recoger los datos y crear el objeto DetalleVenta
private DetalleVenta crearDetalleVenta() {
 int codVenta = leerCodVenta();
 int codigoProducto = leerCodigoProd();
 String descripcionProd = leerDescripcion();
 String talla= leerTalla();
 int cant = leerCantidad();
 double precioUnit = leerPrecio();
 double subTotal = Double.parseDouble(txtSubTotal.getText());
 

 return new DetalleVenta(codVenta, codigoProducto, descripcionProd,talla, cant, precioUnit, subTotal);
}

//Método para agregar el detalle a la lista y actualizar la tabla
private void agregarDetalleAListaYActualizarTabla(DetalleVenta detalle) {
		adv.agregarDetalleVenta(detalle);
		
		 DefaultTableModel model = (DefaultTableModel) table.getModel();
		 model.addRow(new Object[] {
		     detalle.getCodProd(),          
		     detalle.getDescripcion(),
		     detalle.getTalla(),
		     detalle.getCantidad(),
		     detalle.getPrecioUnit(),
		     detalle.getSubtotal()
		 });
}	 

//Método para quitar el último detalle de la lista y actualizar la tabla
private void quitarUltimoDetalle() {
 DefaultTableModel model = (DefaultTableModel) table.getModel();

 // Verifica si hay filas en la tabla
 if (model.getRowCount() > 0) {
     // Eliminar el último detalle de la lista
     int lastRowIndex = model.getRowCount() - 1;
    
     // Eliminar la fila de la tabla
     model.removeRow(lastRowIndex);
 } else {
     mensaje("No hay detalles para quitar.");
 }
}

//Metodos para btnGenrarBoleta

private void generarBoleta() {
    // Verificar si hay al menos un detalle en la tabla antes de continuar
    DefaultTableModel model = (DefaultTableModel) table.getModel();
    if (model.getRowCount() == 0) {
        mensaje("No hay detalles para generar la boleta.");
        return;
    }

    // Obtener el código de venta (incrementar solo una vez aquí)
    int codVenta = obtenerNuevoCodigoVenta();

    // Obtener los datos de los campos de texto
    int codCliente = leerCodigoCli();
    String nombreCliente = txtNombCli.getText().trim() + " " + txtApeCli.getText().trim();
    int codEmpleado = leerCodEmp();
    String fecha = txtFechaVenta.getText().trim();
    double importeTotal = leerTotal();

    // Crear una nueva venta
    Venta nuevaVenta = new Venta(codVenta, codCliente, nombreCliente, codEmpleado, fecha, importeTotal);
    Arreglo_Venta arregloVenta = new Arreglo_Venta();

    // Agregar la nueva venta al Arreglo_Venta
    arregloVenta.agregarVenta(nuevaVenta);
    arregloVenta.grabarVenta();

    // Recorremos sobre las filas de la tabla para agregar detalles de la venta
    Arreglo_DetalleVenta arregloDetalleVenta = new Arreglo_DetalleVenta();
    
    for (int i = 0; i < model.getRowCount(); i++) {
        int codigoProducto = Integer.parseInt(model.getValueAt(i, 0).toString());
        String descripcionProd = model.getValueAt(i, 1).toString();
        String talla = model.getValueAt(i, 2).toString();
        int cantidad = Integer.parseInt(model.getValueAt(i, 3).toString());
        double precioUnit = Double.parseDouble(model.getValueAt(i, 4).toString());
        double subTotal = Double.parseDouble(model.getValueAt(i, 5).toString());

        // Crear un objeto DetalleVenta y agregarlo al ArrayList
        DetalleVenta detalleVenta = new DetalleVenta(codVenta, codigoProducto, descripcionProd, talla, cantidad, precioUnit, subTotal);
        arregloDetalleVenta.agregarDetalleVenta(detalleVenta);
    }

    // Aquí se puede grabar los detalles si el método existe
    arregloDetalleVenta.grabarDetalleVenta();

    // Mostrar un mensaje de éxito
    mensaje("Boleta generada correctamente.");

    // Limpiar los campos después de generar la boleta
    limpiarTodosLosCampos();
}

//Variable de clase para almacenar el total acumulado
private double totalBoleta = 0.0;

//Método para sumar subtotales y actualizar el campo txtTotalBoleta
public void actualizarTotalBoleta() {
 // Leer el valor del subtotal desde la caja de texto txtSubTotal
 String textoSubtotal = txtSubTotal.getText();
 
 // Convertir el valor del subtotal a un número de tipo double
 double subtotal = Double.parseDouble(textoSubtotal);
 
 // Sumar el subtotal al total acumulado
 totalBoleta += subtotal;
 
 // Mostrar el total acumulado en la caja de texto txtTotalBoleta
 txtTotalBoleta.setText(""+totalBoleta);
}

/*
private boolean verificarCampos() {
    JTextField[] campos = {
        txtCodBoleta,
        txtCodCli,
        txtNombCli,
        txtCodEmp,
        txtFechaVenta
    };   
    for (JTextField campo : campos) {
        if (campo.getText().trim().isEmpty()) {
            return false; // Si algún campo está vacío, retorna false
        }
    }
    return true; // Todos los campos obligatorios están llenos
}*/


private void limpiarTodosLosCampos() {
    txtCodCli.setText("");
    txtNombCli.setText("");
    txtApeCli.setText("");
    txtSubTotal.setText("");
    txtCant.setText("1");
 // Actualizar el campo txtCodBoleta con el nuevo código
    txtCodBoleta.setText(String.valueOf(obtenerNuevoCodigoVenta()));
    DefaultTableModel model = (DefaultTableModel) table.getModel();
    model.setRowCount(0); // Limpia las filas sin afectar las columnas
    txtCodCli.requestFocus();
}

private void limpiarCampos() {
    //Limpiar el campo txtSubTotal para agregar la compra de un nuevo prod de un mismo cliente
    txtSubTotal.setText("");
    
    //Restablecer el campo txtCant a 1
    txtCant.setText("1");
}

//Método para obtener y aumentar el código de venta
private int obtenerNuevoCodigoVenta() {
 return ultimoCodigoVenta++; // Retorna el código actual y lo incrementa en 1
}

    public void obtenerFechaActual(String[] args) {
        // Obtener la fecha y hora actual
        LocalDateTime fechaActual = LocalDateTime.now();
        // Definir el formato deseado
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        // Formatear la fecha
        String fechaFormateada = fechaActual.format(formato);
        txtFechaVenta.setText(""+fechaFormateada);
    }

	
	//Metodos para leer los valores
	public int leerCodigoProd() {
	    return Integer.parseInt(txtCodProd.getText());
	}

	public int leerCantidad() {
	    return Integer.parseInt(txtCant.getText());
	}

	public String leerDescripcion() {
	    return comboBox.getSelectedItem().toString();
	}

	public double leerPrecio() {
	    return Double.parseDouble(txtPrecioUnit.getText());
	}

	public String leerCodigoCliente() {
	    return txtCodCli.getText(); 
	}

	public String leerTalla() {
	    return cboTalla.getSelectedItem().toString();  
	}
	
	public int leerCodigoCli() {
	    return Integer.parseInt(txtCodCli.getText());
	}
	public int leerCodVenta() {
		return Integer.parseInt(txtCodBoleta.getText().trim());
	}
	public int leerCodEmp() {
		return Integer.parseInt(txtCodEmp.getText().trim());
	}
	public double leerTotal() {
		return Double.parseDouble(txtTotalBoleta.getText().trim());
	}
	
	
	
	
	
	   void mensaje(String s) {
	        JOptionPane.showMessageDialog(this, s);
	    }

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnAgregarABoleta) {
        	actionPerformedBtnAgregarABoleta(e);
        }
        if (e.getSource() == btnQuitarDeBoleta) {
        	actionPerformedBtnQuitarDeBoleta(e);
        }
        if (e.getSource() == btnConsultar) {
            actionPerformedBtnConsultar(e);
        }
        if (e.getSource() == btnNuevoProd) {
        	actionPerformedBtnNuevoProd(e);
        }
        if (e.getSource() == btnLimpiar) {
        	actionPerformedBtnLimpiar(e);
        }
        if (e.getSource() == btnNuevaBoleta) {
        	actionPerformedBtnNuevaBoleta(e);
        }
        if (e.getSource() == btnGenerarBoleta) {
        	actionPerformedBtnGenerarBoleta(e);
        }
        if (e.getSource() == btnCalcularImporte) {
        	actionPerformedBtnCalcularImporte(e);
        } 
		
	}


}