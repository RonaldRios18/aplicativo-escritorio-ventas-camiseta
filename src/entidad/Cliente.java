package entidad;

public class Cliente {
	//Atributos Privados
	private int codCli;
	private String nombCli;
	private String apeCli;
	private String dirCli;
	private int telCli;
	private int dniCli;
	//Constructor
	public Cliente(int codCli, String nombCli,
			String apeCli, String dirCli,
			int telCli, int dniCli) {
		this.codCli = codCli;
		this.nombCli = nombCli;
		this.apeCli = apeCli;
		this.dirCli = dirCli;
		this.telCli = telCli;
		this.dniCli = dniCli;
	}
	//Metodos get/set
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

	public String getApeCli() {
		return apeCli;
	}

	public void setApeCli(String apeCli) {
		this.apeCli = apeCli;
	}

	public String getDirCli() {
		return dirCli;
	}

	public void setDirCli(String dirCli) {
		this.dirCli = dirCli;
	}

	public int getTelCli() {
		return telCli;
	}

	public void setTelCli(int telCli) {
		this.telCli = telCli;
	}

	public int getDniCli() {
		return dniCli;
	}

	public void setDniCli(int dniCli) {
		this.dniCli = dniCli;
	}	
}
