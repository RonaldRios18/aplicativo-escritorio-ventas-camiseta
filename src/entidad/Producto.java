package entidad;

public class Producto {
	//Atributos Privadas
	private int codProd;
	private String descProd;
	private double precioUnit;
	private int stockActual;
	private int stockMin;
	private int stockMax;
	//Constructor
	public Producto(int codProd, String descProd
			, double precioUnit, int
			stockActual, int stockMin,
			int stockMax) {
		this.codProd = codProd;
		this.descProd = descProd;
		this.precioUnit = precioUnit;
		this.stockActual = stockActual;
		this.stockMin = stockMin;
		this.stockMax = stockMax;
	}
	//Metodos Get/Set
	public int getCodProd() {
		return codProd;
	}
	public void setCodProd(int codProd) {
		this.codProd = codProd;
	}

	public String getDescProd() {
		return descProd;
	}

	public void setDescProd(String descProd) {
		this.descProd = descProd;
	}


	public double getPrecioUnit() {
		return precioUnit;
	}

	public void setPrecioUnit(double precioUnit) {
		this.precioUnit = precioUnit;
	}

	public int getStockActual() {
		return stockActual;
	}

	public void setStockActual(int stockActual) {
		this.stockActual = stockActual;
	}

	public int getStockMin() {
		return stockMin;
	}

	public void setStockMin(int stockMin) {
		this.stockMin = stockMin;
	}

	public int getStockMax() {
		return stockMax;
	}

	public void setStockMax(int stockMax) {
		this.stockMax = stockMax;
	}
	

	}	

