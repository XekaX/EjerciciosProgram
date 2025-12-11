package modelo;

import java.time.LocalDate;

public class Empleado extends Persona {
	private String cargo;
	private LocalDate fechaAlta;
	
	public Empleado(String dni, String nombre, LocalDate fechaNacimiento, Genero genero, String localidad, String cargo, LocalDate fechaAlta) {
		super(dni, nombre, fechaNacimiento, genero, localidad);
		this.cargo = cargo;
		this.fechaAlta = LocalDate.now();
		
	}

	public String getCargo() {
		return cargo;
	}

	public void setCargo(String cargo) {
		this.cargo = cargo;
	}

	public LocalDate getFechaAlta() {
		return fechaAlta;
	}

	public void setFechaAlta(LocalDate fechaAlta) {
		this.fechaAlta = fechaAlta;
	}

	public LocalDate fechaHoy() {
		return this.fechaAlta = LocalDate.now();
	}

	@Override
	public String toString() {
		return "Empleado [cargo=" + cargo + ", fechaAlta=" + fechaAlta + "]";
	}
	
	

}
