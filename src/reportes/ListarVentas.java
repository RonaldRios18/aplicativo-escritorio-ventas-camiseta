package reportes;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JScrollPane;
import operacion.Arreglo_Venta;
import entidad.Venta;
import javax.swing.JTextArea;

public class ListarVentas extends JDialog implements ActionListener {

    private static final long serialVersionUID = 1L;
    private JButton btnListar; // Nuevo botón 
    private Arreglo_Venta arregloVentas;
    private JTextArea txtListado;

    public static void main(String[] args) {
        try {
            ListarVentasPorClientes dialog = new ListarVentasPorClientes();
            dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
            dialog.setVisible(true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public ListarVentas() {
        setBounds(100, 100, 588, 543);
        getContentPane().setLayout(null);
        
        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(10, 38, 552, 455);
        getContentPane().add(scrollPane);
        
        txtListado = new JTextArea();
        txtListado.setFont(new Font("Monospaced", Font.PLAIN, 16));
        scrollPane.setViewportView(txtListado);
        
        btnListar = new JButton("Listar Ventas");
        btnListar.addActionListener(this);
        btnListar.setBounds(219, 11, 130, 23);
        getContentPane().add(btnListar);
        
        arregloVentas = new Arreglo_Venta();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnListar) {
            actionPerformedBtnListar(e);
        } 
    }
    
    protected void actionPerformedBtnListar(ActionEvent e) {
        listarVentas();
    }



    void listarVentas() {
        StringBuilder reportBuilder = new StringBuilder();

        for (int i = 0; i < arregloVentas.longitud(); i++) {
            Venta venta = arregloVentas.obtener(i);
            imprimir(reportBuilder, "Código de Venta: " + venta.getCodVenta());
            imprimir(reportBuilder, "Código de Cliente: " + venta.getCodCli());
            imprimir(reportBuilder, "Nombre del Cliente: " + venta.getNombCli());
            imprimir(reportBuilder, "Código de Empleado: " + venta.getCodEmp());
            imprimir(reportBuilder, "Fecha: " + venta.getFecha());
            imprimir(reportBuilder, "Importe Total: " + venta.getImporteTotal());
            imprimir(reportBuilder, "----------------------------------------------------");
        }

        txtListado.setText(reportBuilder.toString());
    }

   
    void imprimir(StringBuilder reportBuilder, String s) {
        reportBuilder.append(s).append("\n");
    }
}
