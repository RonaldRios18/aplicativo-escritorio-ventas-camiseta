package entidad;

public class DetalleVenta {
	//Atributos privados
	private int codVenta, codProd;
    private String descripcion, talla;
    private int  cantidad;
    private double precioUnit, subtotal;
   //Constructor
    public DetalleVenta(int codVenta,
    		int codProd, String descripcion,
    		String talla,
    		int cantidad, double precioUnit,
			double subtotal) {
    	this.codVenta =codVenta;
		this.codProd = codProd;
		this.descripcion = descripcion;
		this.talla= talla;
		this.cantidad = cantidad;
		this.precioUnit = precioUnit;
		this.subtotal = calcularImporte();
	}
    
    
    
    
    
    public String getTalla() {
		return talla;
	}
	public void setTalla(String talla) {
		this.talla = talla;
	}
	//Metodos Get/set
	public int getCodVenta() {
		return codVenta;
	}


	public void setCodVenta(int codVenta) {
		this.codVenta = codVenta;
	}


	public int getCodProd() {
        return codProd;
    }

    public void setCodProd(int codProd) {
        this.codProd = codProd;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecioUnit() {
        return precioUnit;
    }

    public void setPrecioUnit(double precioUnit) {
        this.precioUnit = precioUnit;
    }
    
    //Metodos Get/Set
	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public double getSubtotal() {
		return subtotal;
	}

	public void setSubtotal(double subtotal) {
		this.subtotal = subtotal;
	}

	//Metodos de operaciones
	public double calcularImporte() {
		return cantidad * precioUnit;
	}
	
}
