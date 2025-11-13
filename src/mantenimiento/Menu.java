package mantenimiento;

import java.awt.EventQueue;
import almacen.AgregarStock;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import reportes.*;


import ventas.GenerarVenta;

import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Font;

public class Menu extends JFrame implements ActionListener {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JMenuBar menuBar;
	private JMenu mnNewMenu;
	private JMenu mnNewMenu_1;
	private JMenu mnNewMenu_2;
	private JMenuItem mntmNewMenuItem;
	private JMenuItem mntmNewMenuItem_3;
	private JMenu mnNewMenu_5;
	private JMenu mnNewMenu_6;
	private JMenuItem mntmNewMenuItem_1;
	private JMenuItem mntmNewMenuItem_7;
	private JMenuItem mntmNewMenuItem_6;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Menu frame = new Menu();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Menu() {
		setFont(new Font("Californian FB", Font.BOLD, 14));
		setTitle("ICONIC FUTBOL");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 514, 343);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		menuBar = new JMenuBar();
		menuBar.setBounds(0, 0, 504, 22);
		contentPane.add(menuBar);
		
		mnNewMenu = new JMenu("Archivo");
		menuBar.add(mnNewMenu);
		
		mntmNewMenuItem = new JMenuItem("Salir");
		mntmNewMenuItem.addActionListener(this);
		mnNewMenu.add(mntmNewMenuItem);
		
		mnNewMenu_1 = new JMenu("Mantenimiento");
		menuBar.add(mnNewMenu_1);
		
		mnNewMenu_5 = new JMenu("Clientes");
		mnNewMenu_1.add(mnNewMenu_5);
		
		mntmNewMenuItem_1 = new JMenuItem("Mantenimiento Cliente");
		mntmNewMenuItem_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				MantenimientoCliente d = new MantenimientoCliente();
				d.setLocationRelativeTo(Menu.this);
				d.setVisible(true);	
			
			}
		});
		mnNewMenu_5.add(mntmNewMenuItem_1);
		
		mnNewMenu_6 = new JMenu("Productos");
		mnNewMenu_1.add(mnNewMenu_6);
		
		mntmNewMenuItem_7 = new JMenuItem("Mantenimiento Producto");
		mntmNewMenuItem_7.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				MantenimientoProducto d = new MantenimientoProducto();
				d.setLocationRelativeTo(Menu.this);
				d.setVisible(true);	
			
			}
		});
		mnNewMenu_6.add(mntmNewMenuItem_7);
		
		JMenu mnNewMenu_8 = new JMenu("Empleados");
		mnNewMenu_1.add(mnNewMenu_8);
		
		JMenuItem mntmNewMenuItem_4 = new JMenuItem("Mantenimiento Empleado");
		mntmNewMenuItem_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				MantenimientoEmpleado d = new MantenimientoEmpleado();
				d.setLocationRelativeTo(Menu.this);
				d.setVisible(true);	
			}
		});
		mnNewMenu_8.add(mntmNewMenuItem_4);
		
		mnNewMenu_2 = new JMenu("Ventas");
		menuBar.add(mnNewMenu_2);
		
		mntmNewMenuItem_3 = new JMenuItem("Generar Venta");
		mntmNewMenuItem_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				GenerarVenta d = new GenerarVenta();
				d.setLocationRelativeTo(this);
				d.setVisible(true);
			
			}
		});
		mnNewMenu_2.add(mntmNewMenuItem_3);
		
		JMenu mnNewMenu_3 = new JMenu("Almacen");
		menuBar.add(mnNewMenu_3);
		
		JMenuItem mntmNewMenuItem_2 = new JMenuItem("Agregar Stock");
		mntmNewMenuItem_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AgregarStock d = new AgregarStock();
				d.setLocationRelativeTo(Menu.this);
				d.setVisible(true);
			}
		});
		mnNewMenu_3.add(mntmNewMenuItem_2);
		
		JMenu mnNewMenu_4 = new JMenu("Reporte");
		menuBar.add(mnNewMenu_4);
		
		JMenuItem mntmNewMenuItem_5 = new JMenuItem("Listar Ventas");
		mntmNewMenuItem_5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ListarVentas d = new ListarVentas();
				d.setLocationRelativeTo(Menu.this);
				d.setVisible(true);
			}
		});
		mnNewMenu_4.add(mntmNewMenuItem_5);
		
		mntmNewMenuItem_6 = new JMenuItem("Listar Ventas por Clientes");
		mntmNewMenuItem_6.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ListarVentasPorClientes d = new ListarVentasPorClientes();
				d.setLocationRelativeTo(Menu.this);
				d.setVisible(true);
			}
		});
		mnNewMenu_4.add(mntmNewMenuItem_6);
	}
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == mntmNewMenuItem) {
			actionPerformedMntmNewMenuItem(e);
		}
	}
	
	protected void actionPerformedMntmNewMenuItem(ActionEvent e) {
		System.exit(0);
	}
}
