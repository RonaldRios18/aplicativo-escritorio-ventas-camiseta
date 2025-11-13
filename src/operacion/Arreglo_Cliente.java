package operacion;
//importando ArrayList
import java.util.ArrayList;

import entidad.Cliente;

//importando clases para trabajar con archivos de texto
import java.io.PrintWriter;
import java.io.FileWriter;

import java.io.BufferedReader;
import java.io.FileReader;

public class Arreglo_Cliente {
//Declarando un objeto de tipo Array List
	private ArrayList<Cliente>cli;
//Constructor para crear ArrayList

public Arreglo_Cliente() {
	//creando el objeto cli
	cli=new ArrayList<Cliente>();
	listarCliente();
}
//Metodo adicionar
public void Adicionar(Cliente c) {
	cli.add(c);
}
//Metodo longitud que retorne la cantidad de objetos registrados
public int longitud() {
	return cli.size();
}
//Metodo para obtener posicion
public Cliente obtener(int posi) {
	return cli.get(posi);
}

//Metodo buscar
public Cliente buscar(int codigo) {
	for(int x=0;x<longitud();x++)
		if(obtener(x).getCodCli()==codigo)
			return obtener(x);
	return null;
}
//Metodo eliminar
public void eliminarCliente(Cliente obj) {
	cli.remove(obj);
}


//Metodo para grabar Cliente
public void grabarCliente() {
	try {
		//1 declarar un objeto para pw
				PrintWriter pw;
			//2 declarar un objeto para la clase Cliente
				Cliente obj;
			//3 declarar una variable linea
				String linea;
			//4 crear el objeto pw, acompañado con fw
			pw=new PrintWriter(new FileWriter("Cliente.txt"));
			   //fw... crea el archivo, abre el archivo en modo de escritura
			//hacer el recorrido
			for(int x=0;x<longitud();x++) { //para arraylist
			 //obteniendo lo que tiene per al objeto obj
			obj=cli.get(x);
			//crear una fila de datos para 
			//enviar al archivo de texto
			linea=obj.getCodCli()+";"+
			      obj.getNombCli()+";"+
				  obj.getApeCli()+";"+
			      obj.getDirCli()+";"+
			      obj.getTelCli()+";"+
			      obj.getDniCli();
			//imprimir los datos que contiene linea
			//utilizando pw y su metodo println
			pw.println(linea);
			}		
			//Cerrando el pw
			pw.close();				
	} catch (Exception e) {
	
	}
}
private void listarCliente() {
	try {	
		//1 declarar un objeto de tipo br
		BufferedReader br;
	//declarar un variable linea
		String linea;
	//declarar un arreglo unidimensional de tipo String
		String misdatos[];
	//Declarar variables para cada dato
		int cod;
		String nom;
		String ape;
		String dire;
		int telefono,dni;
//Crear los objetos br, fr
	br=new BufferedReader(new FileReader("Cliente.txt"));	
		//FileReader...reconoce el archivo existente, abre el archivo en modo de lectura
	while((linea=br.readLine())!=null) {
		//cargar los datos al arreglo de la variable linea
		misdatos=linea.split(";");
		cod=Integer.parseInt(misdatos[0]);
		nom=misdatos[1];
		ape=misdatos[2];
		dire=misdatos[3];
		telefono=Integer.parseInt(misdatos[4]);
		dni=Integer.parseInt(misdatos[5]);
		//ADICIONANDO LOS DATOS DE CADA VARIABLE 
		//AL OBJETO cli
		cli.add(new Cliente(cod, nom, ape,dire, telefono,dni));
	}
	//cerrando el br
	br.close();
		
		
		
	} catch (Exception e) {
		// TODO: handle exception
	}
}


}
