package modelo;

public class Producto {
	
	private String cod;
	private String Nombre;
	private float precio;
	private int cantidad;
	
	public Producto(String cod, String nombre, float precio, int cantidad) {
		super();
		this.cod = cod;
		Nombre = nombre;
		this.precio = precio;
		this.cantidad = cantidad;
	}

	public String getCod() {
		return cod;
	}

	public void setCod(String cod) {
		this.cod = cod;
	}

	public String getNombre() {
		return Nombre;
	}

	public void setNombre(String nombre) {
		Nombre = nombre;
	}

	public float getPrecio() {
		return precio;
	}

	public void setPrecio(float precio) {
		this.precio = precio;
	}

	public int getCantidad() {
		return cantidad;
	}

	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}

	@Override
	public String toString() {
		return "Producto [cod=" + cod + ", Nombre=" + Nombre + ", precio=" + precio + ", cantidad=" + cantidad + "]";
	}
	
	
	public void sumarStock(int cantidad) {
	    this.cantidad += cantidad;
	}
	
}
