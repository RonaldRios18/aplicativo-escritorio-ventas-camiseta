package operacion;

import entidad.DetalleVenta;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;

public class Arreglo_DetalleVenta {
	// Lista para almacenar los detalles de las ventas
    ArrayList<DetalleVenta> listaDetalleVentas = new ArrayList<DetalleVenta>();
    //Constructor
    public Arreglo_DetalleVenta() {
    	//Creando el objeto listaVentas
    	listaDetalleVentas = new ArrayList<DetalleVenta>();
    	//Agregando datos al objeto
    	listaDetalleVentas.add(new DetalleVenta(1000, 3000, "Camiseta Argentina","S", 4, 99.50, 398));
    	listarDetalleVentas();
      	
	}
    public int longitud() {
    	return listaDetalleVentas.size();
    }
    
    // Método para agregar un nuevo detalle de venta
    public void agregarDetalleVenta(DetalleVenta detalle) {
        listaDetalleVentas.add(detalle);    
    }
    public DetalleVenta obtener(int posi) {
    	return listaDetalleVentas.get(posi);
    }
    
    
 // Método para obtener los detalles de una venta en particular
    public ArrayList<DetalleVenta> obtenerDetallesDeVenta(int codVenta) {
        ArrayList<DetalleVenta> detalles = new ArrayList<>();
        for (DetalleVenta detalle : listaDetalleVentas) {
            if (detalle.getCodVenta() == codVenta) {
                detalles.add(detalle);
            }
        }
        return detalles;
    }
    //Metodo para grabar  DetalleVenta
    public void grabarDetalleVenta() {
    	try {
    		//1 declarar un objeto para pw
    				PrintWriter pw;
    			//2 declarar un objeto para la clase Venta
    				DetalleVenta obj;
    			//3 declarar una variable linea
    				String linea;
    			//4 crear el objeto pw, acompañado con fw
    			pw=new PrintWriter(new FileWriter("DetalleVenta.txt"));
    			   //fw... crea el archivo, abre el archivo en modo de escritura
    			//hacer el recorrido
    			for(int x=0;x<longitud();x++) { //para arraylist
    			 //obteniendo lo que tiene per al objeto obj
    			obj=listaDetalleVentas.get(x);
    			//crear una fila de datos para 
    			//enviar al archivo de texto
    			linea=obj.getCodVenta()+";"+
    			      obj.getCodProd()+";"+
    				  obj.getDescripcion()+";"+
    			      obj.getTalla()+";"+
    			      obj.getCantidad()+";"+
    			      obj.getPrecioUnit()+";"+
    			      obj.getSubtotal();
    			//imprimir los datos que contiene linea
    			//utilizando pw y su metodo println
    			pw.println(linea);
    			}		
    			//Cerrando el pw
    			pw.close();				
    	} catch (Exception e) {
    	
    	}
    }   
    private void listarDetalleVentas() {
    	try {	
    		//1 declarar un objeto de tipo br
    		BufferedReader br;
    	//declarar un variable linea
    		String linea;
    	//declarar un arreglo unidimensional de tipo String
    		String misdatos[];
    	//Declarar variables para cada dato
    		int codVenta;
    		int codProd;
    		String descrip;
    		String talla;
    		int cant;
    		double precioUnit;
    		double subTotal;
    //Crear los objetos br, fr
    	br=new BufferedReader(new FileReader("DetalleVenta.txt"));	
    		//FileReader...reconoce el archivo existente, abre el archivo en modo de lectura
    	while((linea=br.readLine())!=null) {
    		//cargar los datos al arreglo de la variable linea
    		misdatos=linea.split(";");
    		codVenta=Integer.parseInt(misdatos[0]);
    		codProd=Integer.parseInt(misdatos[1]);
    		descrip=misdatos[2];
    		talla=misdatos[3];
    		cant=Integer.parseInt(misdatos[4]);
    		precioUnit=Double.parseDouble(misdatos[5]);
    		subTotal=Double.parseDouble(misdatos[6]);
    		//ADICIONANDO LOS DATOS DE CADA VARIABLE 
    		//AL OBJETO cli
    		listaDetalleVentas.add(new DetalleVenta(codVenta, codProd, descrip,talla, cant, precioUnit, subTotal));
    	}
    	//cerrando el br
    	br.close();
    		
    	} catch (Exception e) {
    		
    	}
    }
}