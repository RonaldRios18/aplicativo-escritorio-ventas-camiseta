package operacion;
import entidad.Venta;


import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
public class Arreglo_Venta {
    // Lista para almacenar las ventas
    private ArrayList<Venta> listaVentas = new ArrayList<Venta>();
    //Constructor
    public Arreglo_Venta() {
    	//Creando el objeto listaVentas
    	listaVentas = new ArrayList<Venta>();
    	//Agregando datos al objeto
    	listaVentas.add(new Venta(1000, 100, "Jorge Estrada", 505, "12/05/2024", 886));	
    	listarVentas();
	}
  //Metodo para obtener posicion
    public Venta obtener(int posi) {
    	return listaVentas.get(posi);
    }
   
    // Método para agregar una nueva venta
    public void agregarVenta(Venta venta) {
        listaVentas.add(venta);       
    }

    // Método para obtener todas las ventas
    public ArrayList<Venta> obtenerVentas() {
        return listaVentas;
    }
    
    public int longitud() {
    	return listaVentas.size();
    }
    public int codigoAutomatico() {
		if (longitud() == 0) return 202010001;
		return obtener(longitud()-1).getCodVenta() + 1;
	}
 
    
  //Metodo para grabar Venta
    public void grabarVenta() {
    	try {
    		//1 declarar un objeto para pw
    				PrintWriter pw;
    			//2 declarar un objeto para la clase Venta
    				Venta obj;
    			//3 declarar una variable linea
    				String linea;
    			//4 crear el objeto pw, acompañado con fw
    			pw=new PrintWriter(new FileWriter("Venta.txt"));
    			   //fw... crea el archivo, abre el archivo en modo de escritura
    			//hacer el recorrido
    			for(int x=0;x<longitud();x++) { //para arraylist
    			 //obteniendo lo que tiene per al objeto obj
    			obj=listaVentas.get(x);
    			//crear una fila de datos para 
    			//enviar al archivo de texto
    			linea=obj.getCodVenta()+";"+
    			      obj.getCodCli()+";"+
    				  obj.getNombCli()+";"+
    			      obj.getCodEmp()+";"+
    			      obj.getFecha()+";"+
    			      obj.getImporteTotal();
    			//imprimir los datos que contiene linea
    			//utilizando pw y su metodo println
    			pw.println(linea);
    			}		
    			//Cerrando el pw
    			pw.close();				
    	} catch (Exception e) {
    	
    	}
    }
    
    private void listarVentas() {
    	try {	
    		//1 declarar un objeto de tipo br
    		BufferedReader br;
    	//declarar un variable linea
    		String linea;
    	//declarar un arreglo unidimensional de tipo String
    		String misdatos[];
    	//Declarar variables para cada dato
    		int codVenta;
    		int codCli;
    		String nombCli;
    		int codEmp;
    		String fecha;
    		double impTotal;
    //Crear los objetos br, fr
    	br=new BufferedReader(new FileReader("Venta.txt"));	
    		//FileReader...reconoce el archivo existente, abre el archivo en modo de lectura
    	while((linea=br.readLine())!=null) {
    		//cargar los datos al arreglo de la variable linea
    		misdatos=linea.split(";");
    		codVenta=Integer.parseInt(misdatos[0]);
    		codCli=Integer.parseInt(misdatos[1]);
    		nombCli=misdatos[2];
    		codEmp=Integer.parseInt(misdatos[3]);
    		fecha=misdatos[4];
    		impTotal=Double.parseDouble(misdatos[5]);
    		//ADICIONANDO LOS DATOS DE CADA VARIABLE 
    		//AL OBJETO cli
    		listaVentas.add(new Venta(codVenta, codCli, nombCli, codEmp, fecha, impTotal));
    	}
    	//cerrando el br
    	br.close();
    		
    	} catch (Exception e) {
    		
    	}
    }
	
   
}
