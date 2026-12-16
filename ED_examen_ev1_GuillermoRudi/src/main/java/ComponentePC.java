

public class ComponentePC {
	
	private String codigoReferencia;
	private String modelo;
	private String categoria;
	private double precioBase;
	private int stock;
	private boolean reacondicionado;
	
	
	public ComponentePC(String codigoReferencia, String modelo, String categoria, double precioBase, int stock, boolean reacondicionado) 
	{
		this.codigoReferencia = codigoReferencia;
		this.modelo = modelo;
		this.categoria = categoria;
		this.precioBase = precioBase;
		this.stock = stock;
		this.reacondicionado = reacondicionado;
	}
	public ComponentePC() 
	{
		codigoReferencia = "";
		modelo = "";
		categoria = "";
		precioBase = 0;
		stock = 0;
		reacondicionado = false;
	}

	public String getCodigoReferencia() {
		return codigoReferencia;
	}

	public void setCodigoReferencia(String codigoReferencia) {
		this.codigoReferencia = codigoReferencia;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public String getCategoria() {
		return categoria;
	}

	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}

	public double getPrecioBase() {
		return precioBase;
	}

	public void setPrecioBase(double precioBase) {
		this.precioBase = precioBase;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	public boolean isReacondicionado() {
		return reacondicionado;
	}

	public void setReacondicionado(boolean reacondicionado) {
		this.reacondicionado = reacondicionado;
	}
	
	public String calcularMesesGarantia() {
		String garantia = "";
		switch(this.categoria) 
		{
		case "CPU":
			garantia = "36 meses";
			break;
		case "GPU":
			garantia = "36 meses";
			break;
		case "RAM":
			garantia = "60 meses";
			break;
		case "PLACA":
			garantia = "24 meses";
			break;
		default:
			return "12 meses"; 
		}
		return garantia;
	}
	public double CalcularPrecioFinal() 
	{
		if (modelo.equals(reacondicionado)) 
		{
			return this.precioBase * 0.2;
		}
		if (this.precioBase > 500) 
		{
			return (this.precioBase * 0.05) * 0.21;
		}
		if (this.precioBase >= 200 && this.precioBase <= 500) 
		{
			return (this.precioBase * 0.02) * 0.21;
		}
		if (this.precioBase >= 50 && this.precioBase <= 199.99) 
		{
			return this.precioBase * 0.21;
		}
		if (this.precioBase < 5) 
		{
			return (this.precioBase + 5) *0.21;
		}
		return this.precioBase;
	}
	public boolean procesarVenta(int cantidad) 
	{
		if (cantidad <= 0) 
		{
			return false;
		}
		if (cantidad < this.stock) 
		{
			return false;
		}
		if (this.stock <= cantidad) 
		{
			return true;
		}
		return true;
	}
	public boolean equals() 
	{
		if (modelo.equals(this.getCodigoReferencia()))
		{
			return true;
		}
		else return false;
	}
	public String obtenerToString() 
	{
		return codigoReferencia.substring(0) + modelo.substring(0) + categoria.substring(0) + "tiene de precio base:" + precioBase + "tiene" + stock + " de stock, ¿es reacondicionado?" + reacondicionado;
	}
	
}
