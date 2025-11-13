package operacion;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
//importando ArrayList
import java.util.ArrayList;

import entidad.Producto;
public class ArregloProducto {
//Declarando un objeto de tipo Array List
	private ArrayList<Producto>pro;
//Constructor para crear ArrayList

public ArregloProducto() {
	//creando el objeto cli
	pro=new ArrayList<Producto>();
	listarProducto();
}
//Metoedo adicionar
public void Adicionar(Producto p) {
	pro.add(p);
}
//Metodo longitud que retorne la cantidad de objetos registrados
public int longitud() {
	return pro.size();
}
//Metodo para obtener posicion
public Producto obtener(int posi) {
	return pro.get(posi);
}

//Metodo buscar
public Producto buscar(int codigo) {
	for(int x=0;x<longitud();x++)
		if(obtener(x).getCodProd()==codigo)
			return obtener(x);
	return null;
}
//Metodo eliminar
public void eliminarProducto(Producto obj) {
	pro.remove(obj);
}
//Metodo para actualizar el stock de un producto en especi
public void actualizarStock(int codigoProducto, int nuevoStock) {
    for (int i = 0; i < longitud(); i++) {
        Producto prod = obtener(i);
        if (prod.getCodProd() == codigoProducto) {
            prod.setStockActual(nuevoStock); // Actualiza el stock
            break; // Sal del bucle si el producto fue encontrado
        }
    }
    grabarProducto(); // Método que guarda la lista actualizada en el archivo
}

//Metodo para grabar empleado
public void grabarProducto() {
	try {
		//1 declarar un objeto para pw
		PrintWriter pw;
	//2 declarar un objeto para la clase Producto
		Producto obj;
	//3 declarar una variable linea
		String linea;
	//4 crear el objeto pw, acompaÃ±ado con fw
	pw=new PrintWriter(new FileWriter("Producto.txt"));
	   //fw... crea el archivo, abre el archivo en 
	   //modo de escritura
	//hacer el recorrido
	for(int x=0;x<longitud();x++) { //para arraylist
	 //obteniendo lo que tiene per al objeto obj
	obj=pro.get(x);
	//crear una fila de datos para 
	//enviar al archivo de texto
	linea=obj.getCodProd()+";"+
	      obj.getDescProd()+";"+
	      obj.getPrecioUnit()+";"+
	      obj.getStockActual()+";"+
	      obj.getStockMin()+";"+
	      obj.getStockMax();
	//imprimir los datos que contiene linea
	//utilizando pw y su metodo println
	pw.println(linea);
	}
	
	//Cerrando el pw
	pw.close();	
		
	
	
	} catch (Exception e) {
		// TODO: handle exception
	}
}

private void listarProducto() {
	try {
		
		//1 declarar un objeto de tipo br
		BufferedReader br;
	//declarar un variable linea
		String linea;
	//declarar un arreglo unidimensional
	//de tipo String
		String misdatos[];
	//Declarar variables para cada dato
		int cod;
		String desc;
		double precioUn;
		int stockAct,stockMin,stockMax ;
		
		
//Crear los objetos br, fr
	br=new BufferedReader(new FileReader("Producto.txt"));	
		//FileReader...reconoce el archivo existente, 
	  //  abre el archivo en modo de lectura
		//
	while((linea=br.readLine())!=null) {
		//cargar los datos al arreglo de la variable linea
		misdatos=linea.split(";");
		//1020;JULIO VEGA;60.0;1.6
		cod=Integer.parseInt(misdatos[0]);
		desc=misdatos[1];
		precioUn=Double.parseDouble(misdatos[2]);
		stockAct=Integer.parseInt(misdatos[3]);
		stockMin=Integer.parseInt(misdatos[4]);
		stockMax=Integer.parseInt(misdatos[5]);
		//ADICIONANDO LOS DATOS DE CADA VARIABLE 
		//AL OBJETO per
		pro.add(new Producto(cod, desc, precioUn, stockAct, stockMin, stockMax));
	}
	//cerrando el br
	br.close();
		
		
		
	} catch (Exception e) {
		// TODO: handle exception
	}
}


}
