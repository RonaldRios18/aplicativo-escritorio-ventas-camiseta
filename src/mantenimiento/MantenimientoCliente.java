package mantenimiento;

import java.awt.BorderLayout;
import javax.swing.table.DefaultTableModel;

import entidad.Cliente;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import operacion.Arreglo_Cliente;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.border.EtchedBorder;
import java.awt.SystemColor;

public class MantenimientoCliente extends JDialog implements ActionListener {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	Arreglo_Cliente ac = new Arreglo_Cliente();
    private final JPanel contentPanel = new JPanel();
    private JLabel lblNewLabel;
    private JTextField txtCodigo;
    private JLabel lblNewLabel_1;
    private JTextField txtNombres;
    private JLabel lblNewLabel_2;
    private JTextField txtApellidos;
    private JLabel lblNewLabel_3;
    private JTextField txtDireccion;
    private JLabel lblNewLabel_4;
    private JTextField txtTelef;
    private JLabel lblNewLabel_5;
    private JTextField txtDni;
    private JButton btnRegistrar;
    private JButton btnCancelar;
    DefaultTableModel modelo;
    private JTable tblTable;
    private JScrollPane scrollPane;
    private JButton btnConsultar;
    private JButton btnModificar;
    private JButton btnEliminar;
    private JPanel panel_1;

    public static void main(String[] args) {
        try {
            MantenimientoCliente dialog = new MantenimientoCliente();
            dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
            dialog.setVisible(true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public MantenimientoCliente() {
        setTitle("Mantenimiento Cliente");
        setBounds(100, 100, 690, 437);
        getContentPane().setLayout(new BorderLayout());
        contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
        getContentPane().add(contentPanel, BorderLayout.CENTER);
        contentPanel.setLayout(null);

        btnRegistrar = new JButton("Registrar");
        btnRegistrar.setBackground(SystemColor.controlHighlight);
        btnRegistrar.setBounds(511, 7, 153, 23);
        btnRegistrar.addActionListener(this);
        contentPanel.add(btnRegistrar);

        scrollPane = new JScrollPane();
        scrollPane.setBounds(10, 153, 654, 234);
        contentPanel.add(scrollPane);

        tblTable = new JTable();
        tblTable.setBorder(null);
        tblTable.setFillsViewportHeight(true);
        scrollPane.setViewportView(tblTable);
        //Creando Modelo
        modelo = new DefaultTableModel();
        //Creando Encabezados
        modelo.addColumn("Codigo");
        modelo.addColumn("Nombre");
        modelo.addColumn("Apellido");
        modelo.addColumn("DNI");
        modelo.addColumn("Telefono");
        modelo.addColumn("Direccion");
        //Vinculando el control con el modelo
        tblTable.setModel(modelo);

        JPanel panel = new JPanel();
        panel.setBorder(new EtchedBorder(EtchedBorder.LOWERED, null, null));
        panel.setBounds(10, 8, 491, 95);
        contentPanel.add(panel);
        panel.setLayout(null);

        lblNewLabel = new JLabel("Codigo:");
        lblNewLabel.setBounds(10, 11, 46, 14);
        panel.add(lblNewLabel);

        lblNewLabel_1 = new JLabel("Nombres:");
        lblNewLabel_1.setBounds(10, 36, 56, 14);
        panel.add(lblNewLabel_1);

        lblNewLabel_3 = new JLabel("Direccion:");
        lblNewLabel_3.setBounds(10, 61, 64, 14);
        panel.add(lblNewLabel_3);

        txtCodigo = new JTextField();
        txtCodigo.setText("" + nuevoCod());
        txtCodigo.setBounds(76, 8, 119, 20);
        panel.add(txtCodigo);
        txtCodigo.setColumns(10);

        txtNombres = new JTextField();
        txtNombres.setBounds(76, 33, 119, 20);
        panel.add(txtNombres);
        txtNombres.setColumns(10);

        txtDireccion = new JTextField();
        txtDireccion.setBounds(76, 58, 119, 20);
        panel.add(txtDireccion);
        txtDireccion.setColumns(10);

        lblNewLabel_5 = new JLabel("DNI:");
        lblNewLabel_5.setBounds(229, 11, 46, 14);
        panel.add(lblNewLabel_5);

        lblNewLabel_2 = new JLabel("Apellidos:");
        lblNewLabel_2.setBounds(229, 36, 74, 14);
        panel.add(lblNewLabel_2);

        lblNewLabel_4 = new JLabel("Telefono:");
        lblNewLabel_4.setBounds(229, 61, 64, 14);
        panel.add(lblNewLabel_4);

        txtTelef = new JTextField();
        txtTelef.setBounds(325, 58, 131, 20);
        panel.add(txtTelef);
        txtTelef.setColumns(10);

        txtApellidos = new JTextField();
        txtApellidos.setBounds(325, 33, 131, 20);
        panel.add(txtApellidos);
        txtApellidos.setColumns(10);

        txtDni = new JTextField();
        txtDni.setBounds(325, 8, 131, 20);
        panel.add(txtDni);
        txtDni.setColumns(10);

        panel_1 = new JPanel();
        panel_1.setBounds(511, 7, 153, 153);
        contentPanel.add(panel_1);
        panel_1.setLayout(null);

        btnCancelar = new JButton("Cancelar");
        btnCancelar.setBackground(SystemColor.controlHighlight);
        btnCancelar.setBounds(0, 112, 153, 23);
        btnCancelar.addActionListener(this);
        panel_1.add(btnCancelar);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBackground(SystemColor.controlHighlight);
        btnEliminar.setBounds(0, 84, 153, 21);
        btnEliminar.addActionListener(this);
        panel_1.add(btnEliminar);

        btnModificar = new JButton("Modificar");
        btnModificar.setBackground(SystemColor.controlHighlight);
        btnModificar.setBounds(0, 56, 153, 21);
        btnModificar.addActionListener(this);
        panel_1.add(btnModificar);

        btnConsultar = new JButton("Consultar");
        btnConsultar.setBackground(SystemColor.controlHighlight);
        btnConsultar.setBounds(0, 28, 153, 21);
        btnConsultar.addActionListener(this);
        panel_1.add(btnConsultar);

        listar();
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnCancelar) {
            actionPerformedBtnCancelar(e);
        }
        if (e.getSource() == btnRegistrar) {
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
    //BOTONES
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
 
    //Metodos para Mantenimiento
    void adicionar() {
    	try {
			//Declarar un objeto de tipo Cliente
			Cliente obj=ac.buscar(leerCodigo());
			//Validamos la OBj
			if(obj==null) {
			obj=new Cliente(leerCodigo(), leerNombres(), leerApellidos(), leerDireccion(), leerTelef(), leerDni());
			ac.Adicionar(obj); //Agregar al Array
			ac.grabarCliente();//Almacenamos los datos en el archivo txt
			mensaje("Cliente registrado correctamente");
			listar();
			limpiar();
			}
			else mensaje("El codigo ya existe. INGRESE OTRO");
			txtCodigo.setText("");
			txtCodigo.requestFocus();
		}
		catch (Exception c) {
			mensaje("Ingrese un codigo valido");
		}}
    void consultar() {  	
        try {
            Cliente obj = ac.buscar(leerCodigo());
            if (obj != null) {
                txtNombres.setText(obj.getNombCli());
                txtApellidos.setText(obj.getApeCli());
                txtDni.setText(String.valueOf(obj.getDniCli()));
                txtTelef.setText(String.valueOf(obj.getTelCli()));
                txtDireccion.setText(obj.getDirCli());
            } else {
                mensaje("Cliente no encontrado.");
            }
        } catch (Exception c) {
            mensaje("Error al consultar: " + c.getMessage());
        }
    }

    void modificar() {
        try {
        	
        	  Cliente obj = ac.buscar(leerCodigo());
            if (obj != null) {
                obj.setNombCli(leerNombres());
                obj.setApeCli(leerApellidos());
                obj.setDirCli(leerDireccion());
                obj.setTelCli(leerTelef());
                obj.setDniCli(leerDni());
                ac.grabarCliente();
                mensaje("Cliente modificado correctamente.");
               
                listar();
                limpiar();
            } else {
                mensaje("Cliente no encontrado.");
            }
        } catch (Exception c) {
            mensaje("Error al modificar: " + c.getMessage());
        }
    }

    void eliminar() {
        int mensajito = JOptionPane.showConfirmDialog(null,
                "Está seguro de eliminar",
                "Aviso", JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
   
        Cliente obj = ac.buscar(leerCodigo());
        // Validar mensajito
        if (mensajito == JOptionPane.YES_OPTION) {    
            if (obj != null) {
                ac.eliminarCliente(obj); // Pasa el objeto correcto a eliminar
                ac.grabarCliente();
                mensaje("Registro con código " + obj.getCodCli() + " se ha eliminado");
                listar(); 
                limpiar();
            } else {
                mensaje("No existe código a eliminar");
                limpiar();
            }       
        }
    }
    //Metodos Adicionales
    void limpiar() {
        txtCodigo.setText("" + nuevoCod());
        txtNombres.setText("");
        txtApellidos.setText("");
        txtDireccion.setText("");
        txtTelef.setText("");
        txtDni.setText("");
        txtNombres.requestFocus();
    }

    void listar() {
        modelo.setRowCount(0);
        //Recorrido
        for (int x = 0; x < ac.longitud(); x++) {
            Object misdatos[] = {
                ac.obtener(x).getCodCli(),
                ac.obtener(x).getNombCli(),
                ac.obtener(x).getApeCli(),
                ac.obtener(x).getDniCli(),
                ac.obtener(x).getTelCli(),
                ac.obtener(x).getDirCli(),
               
            };
            //Agregando los datos al arreglo misdatos
            modelo.addRow(misdatos);
        }
    }

    int nuevoCod() {
        if (ac.longitud() == 0) return 1;
        int ultimoIndice = ac.longitud() - 1;
        return ac.obtener(ultimoIndice).getCodCli() + 1;
    }

    void mensaje(String s) {
        JOptionPane.showMessageDialog(this, s);
    }
    
    //Metodos para leer las cajas de texto
    int leerCodigo() {
        return Integer.parseInt(txtCodigo.getText().trim());
    }

    String leerNombres() {
        return txtNombres.getText().trim();
    }

    String leerApellidos() {
        return txtApellidos.getText().trim();
    }

    String leerDireccion() {
        return txtDireccion.getText().trim();
    }

    int leerTelef() {
        return Integer.parseInt(txtTelef.getText().trim());
    }

    int leerDni() {
        return Integer.parseInt(txtDni.getText().trim());
    }
   
}
