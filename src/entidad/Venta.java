package entidad;
import java.util.ArrayList;

public class Venta {
    private int codVenta;
    private int codCli;
    private String nombCli;
    private int codEmp;
    private String  fecha;
    private double importeTotal;
    private ArrayList<DetalleVenta> detallesVenta;  // Lista de detalles
    private static int contVenta;
    private static double sumaImporte;
    public static final String ruc;
    private static int ultimoCodVenta; // Variable estática para generar códigos

    static {
        contVenta = 0;
        sumaImporte = 0.0;
        ruc = "457811258770";
        ultimoCodVenta = 1000;
    }

    public Venta(int codVenta, int codCli, String nombCli,
    		int codEmp, String fecha, double importeTotal) {
    	this.codVenta = ultimoCodVenta++;
        this.codCli = codCli;
        this.nombCli = nombCli;
        this.codEmp = codEmp;
        this.fecha = fecha;
        this.importeTotal = importeTotal;
        this.detallesVenta = new ArrayList<>();
        contVenta++;
        
    }
    
    

    // Método para agregar un detalle a la venta
    public void agregarDetalle(DetalleVenta detalle) {
        detallesVenta.add(detalle);
        importeTotal += detalle.calcularImporte();  // Actualizamos el total
        sumaImporte += importeTotal;  // Acumulador global
    }

    public int getCodVenta() {
        return codVenta;
    }

    public int getCodCli() {
        return codCli;
    }

    public void setCodCli(int codCli) {
        this.codCli = codCli;
    }

    public String getNombCli() {
        return nombCli;
    }

    public void setNombCli(String nombCli) {
        this.nombCli = nombCli;
    }

    public int getCodEmp() {
        return codEmp;
    }

    public void setCodEmp(int codEmp) {
        this.codEmp = codEmp;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public double getImporteTotal() {
        return importeTotal;
    }

    public ArrayList<DetalleVenta> getDetallesVenta() {
        return detallesVenta;
    }

    public static int getContVenta() {
        return contVenta;
    }

    public static double getSumaImporte() {
        return sumaImporte;
    }
}
