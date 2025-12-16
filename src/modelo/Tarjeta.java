package modelo;

import excepciones.NivelAccesoException;

public class Tarjeta {

	private String cod;
	private String nombre;
	private String departamento;
	private int nivelAcceso;

	public Tarjeta(String cod, String nombre, String departamento, int nivelAcceso) 
	        throws NivelAccesoException {
	    super();
	    this.cod = cod;
	    this.nombre = nombre;
	    this.departamento = departamento;
	    
	    nivelAcceso(nivelAcceso);

	    this.nivelAcceso = nivelAcceso;
	}

	public String getCod() {
		return cod;
	}

	public void setCod(String cod) {
		this.cod = cod;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDepartamento() {
		return departamento;
	}

	public void setDepartamento(String departamento) {
		this.departamento = departamento;
	}

	public int getNivelAcceso() {
		return nivelAcceso;
	}

	public void setNivelAcceso(int nivelAcceso) {
		this.nivelAcceso = nivelAcceso;
	}

	@Override
	public String toString() {
		return "Tarjeta [cod=" + cod + ", nombre=" + nombre + ", departamento=" + departamento + ", nivelAcceso="
				+ nivelAcceso + "]";
	}

	public static void nivelAcceso(int nivel) throws NivelAccesoException {
		if (nivel < 0 || nivel > 5) {
			throw new NivelAccesoException("El nivel de la tarjeta debe ser (1/5)");
		}
	}

}
