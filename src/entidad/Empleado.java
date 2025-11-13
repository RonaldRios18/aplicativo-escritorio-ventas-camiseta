package entidad;

public class Empleado {
	//Atributos privados
	private int codEmp;
	private String nombEmp;
	private String apeEmp;
	private int telEmp;
	private int dniEmp;
	private String cargoEmp;
	private double horasTrab;
	private double tarifxHora;
	//Constructor
	public Empleado(int codEmp, String nombEmp,
			String apeEmp, int telEmp, String cargoEmp,
			int dniEmp, double horasTrab, double
			tarifxHora) {
		this.codEmp = codEmp;
		this.nombEmp = nombEmp;
		this.apeEmp = apeEmp;
		this.telEmp = telEmp;
		this.dniEmp = dniEmp;
		this.cargoEmp = cargoEmp;
		this.horasTrab = horasTrab;
		this.tarifxHora = tarifxHora;
	}
	//Metodos Get/Set
	public int getCodEmp() {
		return codEmp;
	}
	public void setCodEmp(int codEmp) {
		this.codEmp = codEmp;
	}
	public String getNombEmp() {
		return nombEmp;
	}



	public void setNombEmp(String nombEmp) {
		this.nombEmp = nombEmp;
	}



	public String getApeEmp() {
		return apeEmp;
	}



	public void setApeEmp(String apeEmp) {
		this.apeEmp = apeEmp;
	}



	public int getTelEmp() {
		return telEmp;
	}



	public void setTelEmp(int telEmp) {
		this.telEmp = telEmp;
	}



	public int getDniEmp() {
		return dniEmp;
	}



	public void setDniEmp(int dniEmp) {
		this.dniEmp = dniEmp;
	}



	public String getCargoEmp() {
		return cargoEmp;
	}



	public void setCargoEmp(String cargoEmp) {
		this.cargoEmp = cargoEmp;
	}



	public double getHorasTrab() {
		return horasTrab;
	}



	public void setHorasTrab(double horasTrab) {
		this.horasTrab = horasTrab;
	}



	public double getTarifxHora() {
		return tarifxHora;
	}



	public void setTarifxHora(double tarifxHora) {
		this.tarifxHora = tarifxHora;
	}

public double sueldo() {
	return horasTrab*tarifxHora;
}

	
}
