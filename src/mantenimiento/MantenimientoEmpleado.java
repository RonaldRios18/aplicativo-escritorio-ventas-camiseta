package mantenimiento;

import java.awt.BorderLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import entidad.Empleado;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import operacion.Arreglo_Empleado;
import javax.swing.border.EtchedBorder;


public class MantenimientoEmpleado extends JDialog implements ActionListener {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	//Declarando un objeto global Arreglo Cliente
	Arreglo_Empleado ae=new Arreglo_Empleado();
	private final JPanel contentPanel = new JPanel();
	private JTextField txtCodigo;
	private JTextField txtNombre;
	private JTextField txtApellido;
	private JTextField txtDNI;
	private JTextField txtTelefono;
	private JTextField txtCargo;
	private JButton btnCancelar;
	private JTextField txtHorasTr;
	private JTextField txtTarifaHora;
	private JButton btnModificar;
	private JButton btnConsultar;
	private JButton btnAdicionar;
	private JButton btnEliminar;
	
	DefaultTableModel modelo;
	private JTable table;


	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			MantenimientoEmpleado dialog = new MantenimientoEmpleado();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public MantenimientoEmpleado() {
		setTitle("Mantenimiento Empleado");
		setBounds(100, 100, 739, 353);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 129, 703, 174);
		contentPanel.add(scrollPane);
		
		table = new JTable();
		table.setFillsViewportHeight(true);
		scrollPane.setViewportView(table);
		
		
		modelo=new DefaultTableModel();
		modelo.addColumn("Codigo");
		modelo.addColumn("Nombre");
		modelo.addColumn("Apellido");
		modelo.addColumn("DNI");
		modelo.addColumn("Telefono");
		modelo.addColumn("Cargo");
		modelo.addColumn("Hrs Trab.");
		modelo.addColumn("TarifaxHora");
		modelo.addColumn("Sueldo");
		
		table.setModel(modelo);
		
		listar();
		
		btnEliminar = new JButton("Eliminar");
		btnEliminar.addActionListener(this);
		btnEliminar.setBounds(603, 49, 110, 21);
		contentPanel.add(btnEliminar);
		
		btnAdicionar = new JButton("Registrar");
		btnAdicionar.addActionListener(this);
		btnAdicionar.setBounds(603, 23, 110, 21);
		contentPanel.add(btnAdicionar);		
		
		btnCancelar = new JButton("Cancelar");
		btnCancelar.addActionListener(this);
		btnCancelar.setBounds(603, 74, 110, 23);
		contentPanel.add(btnCancelar);
		
		JPanel panel = new JPanel();
		panel.setBorder(new EtchedBorder(EtchedBorder.LOWERED, null, null));
		panel.setBounds(20, 11, 573, 102);
		contentPanel.add(panel);
		panel.setLayout(null);
		
		btnModificar = new JButton("Modificar");
		btnModificar.setBounds(471, 70, 89, 21);
		panel.add(btnModificar);
		
		btnConsultar = new JButton("Consultar");
		btnConsultar.setBounds(369, 70, 89, 21);
		panel.add(btnConsultar);
		
		txtTarifaHora = new JTextField();
		txtTarifaHora.setBounds(464, 40, 96, 19);
		panel.add(txtTarifaHora);
		txtTarifaHora.setColumns(10);
		
		JLabel lblTarifaHoraria = new JLabel("Tarifa x Hora");
		lblTarifaHoraria.setBounds(369, 44, 82, 13);
		panel.add(lblTarifaHoraria);
		
		txtHorasTr = new JTextField();
		txtHorasTr.setBounds(464, 10, 96, 19);
		panel.add(txtHorasTr);
		txtHorasTr.setColumns(10);
		
		JLabel lblhorasTrabajadas = new JLabel("Horas Trab.");
		lblhorasTrabajadas.setBounds(369, 14, 82, 13);
		panel.add(lblhorasTrabajadas);
		
		txtDNI = new JTextField();
		txtDNI.setBounds(243, 10, 96, 19);
		panel.add(txtDNI);
		txtDNI.setColumns(10);
		
		txtApellido = new JTextField();
		txtApellido.setBounds(243, 40, 96, 19);
		panel.add(txtApellido);
		txtApellido.setColumns(10);
		
		txtCargo = new JTextField();
		txtCargo.setBounds(243, 70, 96, 19);
		panel.add(txtCargo);
		txtCargo.setColumns(10);
		
		JLabel lblCargo = new JLabel("Cargo");
		lblCargo.setBounds(184, 74, 45, 13);
		panel.add(lblCargo);
		
		JLabel lblApellido = new JLabel("Apellido");
		lblApellido.setBounds(184, 44, 60, 13);
		panel.add(lblApellido);
		
		JLabel lblDNI = new JLabel("DNI");
		lblDNI.setBounds(184, 14, 45, 13);
		panel.add(lblDNI);
		
		JLabel lblCodigo = new JLabel("Codigo");
		lblCodigo.setBounds(10, 14, 45, 13);
		panel.add(lblCodigo);
		
		JLabel lblNombre = new JLabel("Nombre");
		lblNombre.setBounds(10, 44, 72, 13);
		panel.add(lblNombre);
		
		JLabel lblTelefono = new JLabel("Telefono");
		lblTelefono.setBounds(10, 74, 72, 13);
		panel.add(lblTelefono);
		
		txtTelefono = new JTextField();
		txtTelefono.setBounds(67, 70, 96, 19);
		panel.add(txtTelefono);
		txtTelefono.setColumns(10);
		
		txtCodigo = new JTextField();
		txtCodigo.setBounds(67, 10, 96, 19);
		panel.add(txtCodigo);
		txtCodigo.setColumns(10);
		
		txtNombre = new JTextField();
		txtNombre.setBounds(67, 40, 96, 19);
		panel.add(txtNombre);
		txtNombre.setColumns(10);
		btnConsultar.addActionListener(this);
		btnModificar.addActionListener(this);
	}
	
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnCancelar) {
            actionPerformedBtnCancelar(e);
        }
        if (e.getSource() == btnAdicionar) {
            actionPerformedBtnRegistrar(e);
        }
        if (e.getSource() == btnConsultar) {
            actionPerformedBtnConsultar(e);
        }
        if (e.getSource() == btnModificar) {
            actionPerformedBtnModificar(e);
        }
        if (e.getSource() == btnEliminar) {
            actionPerformedBtnEliminar(e);
        }
		
	}
	//Botones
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
	
	void limpieza() {
		txtCodigo.setText("");
		txtNombre.setText("");
		txtApellido.setText("");
		txtDNI.setText("");
		txtTelefono.setText("");
		txtHorasTr.setText("");
		txtTarifaHora.setText("");
		txtCargo.setText("");
		txtNombre.requestFocus();
	}
	void listar() {
		modelo.setRowCount(0);
		for (int x=0;x<ae.longitud();x++) {
		Object misdatos[]= {
				ae.obtener(x).getCodEmp(),
				ae.obtener(x).getNombEmp(),
				ae.obtener(x).getApeEmp(),
				ae.obtener(x).getDniEmp(),
				ae.obtener(x).getTelEmp(),
				ae.obtener(x).getCargoEmp(),
				ae.obtener(x).getHorasTrab(),
				ae.obtener(x).getTarifxHora(),
				ae.obtener(x).sueldo()
		};
		modelo.addRow(misdatos);
		}
	}
	
	 void adicionar() {
		try {
			//Declarar un objeto de tipo Empleado
			Empleado obj=ae.buscar(leerCodigo());
			//Validamos la OBj
			if(obj==null) {
				obj=new Empleado(leerCodigo(), leerNombre(), leerApellido(), leerTelefono(), leerCargo(), leerDNI(), leerHorasTr(), leerTarifaxHora());
			ae.Adicionar(obj);
			ae.grabarEmpleado();
			mensaje("Registrado Exitoso");
			listar();
			limpieza();
			}
			else mensaje("Ya existe Codigo.INGRESE OTRO");
			txtCodigo.setText("");
			txtCodigo.requestFocus();
		}
		catch (Exception c) {
			
		}}
		void consultar() {
			//Declarar un  objeto 
			Empleado obj= ae.buscar(leerCodigo());
			if(obj!=null) {
				txtNombre.setText(obj.getNombEmp());
				txtApellido.setText(obj.getApeEmp());
				txtDNI.setText(""+obj.getDniEmp());
				txtTelefono.setText(""+obj.getTelEmp());
				txtCargo.setText(obj.getCargoEmp());
				txtHorasTr.setText(""+obj.getHorasTrab());
				txtTarifaHora.setText(""+obj.getTarifxHora());
				
			}
			else {
				mensaje("No existe codigo ingresado ingrese otro");
				limpieza();
			}		
	}
	void modificar() {

   		//Declarar un objeto de tipo Persona
   	   	Empleado obj=ae.buscar(leerCodigo());
   	   	// obj=null
   	   	//obj=registros
   	   	//validar obj
   	   	if(obj!=null) {
   	   	obj.setNombEmp(leerNombre());
		obj.setApeEmp(leerApellido());
		obj.setDniEmp(leerDNI());
		obj.setTelEmp(leerTelefono());
		obj.setCargoEmp(leerCargo());
		obj.setHorasTrab(leerHorasTr());
		obj.setTarifxHora(leerTarifaxHora());
   	   	  ae.grabarEmpleado();
   	   	  mensaje("registro con codigo "+obj.getCodEmp()+" se ha modificado correctamente");
   	   	  listar(); 
   	   	  limpieza();
   	   	}
   	   	else
   	   	{
   	   		mensaje("No existe codigo a modificar");
   	   		limpieza();
   	   	}	
   		
   	}
	
   	
   	void eliminar() {
   		
   	//Declarar un objeto de tipo Persona
   		int mensajito;
   	 mensajito=JOptionPane.showConfirmDialog(null,
   			 "Esta seguro de eliminar",
   			 "Aviso",JOptionPane.YES_NO_OPTION,
   			 JOptionPane.QUESTION_MESSAGE);
   	 
   	//validar mensajito
   	 
   	 
   	   	Empleado obj=ae.buscar(leerCodigo());
   	  if(mensajito==JOptionPane.YES_OPTION) { 	
   	     	   	if(obj!=null) {
   	   	 ae.eliminarEmpleado(obj);
   	   	 ae.grabarEmpleado();
   	   	  mensaje("registro con codigo "+obj.getCodEmp()+" se ha eliminado");
   	   	  listar(); 
   	   	  limpieza();
   	   	}
   	   	else
   	   	{
   	   		mensaje("No existe codigo a eliminar");
   	   		limpieza();
   	   	}		
   	  }
   		
   	}
	
	
	
		private void mensaje(String men) {
		    JOptionPane.showMessageDialog(null, men); 
			}

	//M�todos que retornan valor (sin par�metros)
	int leerCodigo() {
		return Integer.parseInt(txtCodigo.getText().trim());
	}
String leerNombre() {
	return txtNombre.getText().trim();
}
String leerApellido() {
	return txtApellido.getText().trim();
}

	//Metodos para leer los inputs
	int leerDNI() {
		return Integer.parseInt(txtDNI.getText().trim());
	}
	int leerTelefono() {
		return Integer.parseInt(txtTelefono.getText().trim());
	}
	String leerCargo() {
		return txtCargo.getText().trim();
	}
	
	int leerHorasTr() {
		return Integer.parseInt(txtHorasTr.getText().trim());
	}
	double leerTarifaxHora() {
		return Double.parseDouble(txtTarifaHora.getText().trim());
	}
}
