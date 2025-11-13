package operacion;
//importando ArrayList
import java.util.ArrayList;

import entidad.Empleado;

//importando clases para trabajar con archivos de texto
import java.io.PrintWriter;
import java.io.FileWriter;

import java.io.BufferedReader;
import java.io.FileReader;

public class Arreglo_Empleado {
//Declarando un objeto de tipo Array List
	private ArrayList<Empleado>em;
//Constructor para crear ArrayList

public  Arreglo_Empleado() {
	//creando el objeto cli
	em=new ArrayList<Empleado>();
	//Agregando datos al objeto em
	//em.add(new Empleado(503, "Saul", "Rodriguez", 986575215, "Vendedor", 48562374, 170, 15));
	//em.add(new Empleado(504, "Sofia", "Flores",986845745, "Cajera", 85756932, 185, 20));
	//em.add(new Empleado(505, "Daniel", "Almada", 963254526, "Administrador", 486953216, 155, 18));
	//em.add(new Empleado(506, "Renato", "Gomez", 932564856, "Supervisor", 78564256, 150, 21));
	//em.add(new Empleado(507, "Ana", "Martinez", 936548265, "Vendedor", 66548523, 170, 15));
listarEmpleados();
}

//Metoedo adicionar
public void Adicionar(Empleado e) {
	em.add(e);
}
//Metodo longitud que retorne la cantidad de objetos registrados
public int longitud() {
	return em.size();
}
//Metodo para obtener posicion
public Empleado obtener(int posi) {
	return em.get(posi);
}
//Metodo buscar
public Empleado buscar(int codigo) {
	for(int x=0;x<longitud();x++)
		if(obtener(x).getCodEmp()==codigo)
			return obtener(x);
	return null;
}
//Metodo eliminar
public void eliminarEmpleado(Empleado obj) {
	em.remove(obj);
}
//Metodo para grebar Persona
public void grabarEmpleado() {
	try {
		//1 declarar un objeto para pw
				PrintWriter pw;
			//2 declarar un objeto para la clase Persona
				Empleado obj;
			//3 declarar una variable linea
				String linea;
			//4 crear el objeto pw, acompañado con fw
			pw=new PrintWriter(new FileWriter("Empleado.txt"));
			   //fw... crea el archivo, abre el archivo en 
			   //modo de escritura
			//hacer el recorrido
			for(int x=0;x<longitud();x++) { //para arraylist
			 //obteniendo lo que tiene per al objeto obj
			obj=em.get(x);
			//crear una fila de datos para 
			//enviar al archivo de texto
			linea=obj.getCodEmp()+";"+
			      obj.getNombEmp()+";"+
				  obj.getApeEmp()+";"+
			      obj.getTelEmp()+";"+
			      obj.getCargoEmp()+";"+
			      obj.getDniEmp()+";"+
			      obj.getHorasTrab()+";"+
			      obj.getTarifxHora();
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
private void listarEmpleados() {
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
		String nom;
		String ape;
		int telefono;
		String cargo;
		int dni;
		double horasTr, tarifXhora;
		
  //Crear los objetos br, fr
	br=new BufferedReader(new FileReader("Empleado.txt"));	
		//FileReader...reconoce el archivo existente, 
	  //  abre el archivo en modo de lectura
		//
	while((linea=br.readLine())!=null) {
		//cargar los datos al arreglo de la variable linea
		misdatos=linea.split(";");
		//1020;JULIO VEGA;60.0;1.6
		cod=Integer.parseInt(misdatos[0]);
		nom=misdatos[1];
		ape=misdatos[2];
		telefono=Integer.parseInt(misdatos[3]);
		cargo=misdatos[4];
		dni=Integer.parseInt(misdatos[5]);
		horasTr=Double.parseDouble(misdatos[6]);
		tarifXhora=Double.parseDouble(misdatos[7]);
		//ADICIONANDO LOS DATOS DE CADA VARIABLE 
		//AL OBJETO per
		em.add(new Empleado(cod, nom, ape, telefono, cargo, dni, horasTr, tarifXhora));
	}
	//cerrando el br
	br.close();
		
		
		
	} catch (Exception e) {
		// TODO: handle exception
	}
}

 

}