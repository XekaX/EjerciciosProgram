package modelo;

import java.time.LocalDate;
import java.util.ArrayList;

public class Alumno {

	private String nif;
	private String nombre;
	private String apellido;
	private LocalDate fecha;
	private Ciclo ciclo; // DAM o DAW
	private boolean repetidor;
	private ArrayList<Modulo> modulos = new ArrayList<>();

	public Alumno(String nif, String nombre, String apellido, LocalDate fecha, Ciclo ciclo, boolean repetidor) {
		this.nif = nif;
		this.nombre = nombre;
		this.apellido = apellido;
		this.fecha = fecha;
		this.ciclo = ciclo;	
		this.repetidor = repetidor;
	}

	// GETTERS Y SETTERS
	public String getNif() {
		return nif;
	}

	public void setNif(String nif) {
		this.nif = nif;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}

	public Ciclo getCiclo() {
		return ciclo;
	}

	public void setCiclo(Ciclo ciclo) {
		this.ciclo = ciclo;
	}

	public boolean isRepetidor() {
		return repetidor;
	}

	public void setRepetidor(boolean repetidor) {
		this.repetidor = repetidor;
	}

	// MÓDULOS SIMPLIFICADOS CON FOR NORMAL
	public ArrayList<Modulo> getModulos() {
		return modulos;
	}

	public void addModulo(String nombre, double nota) {
		modulos.add(new Modulo(nombre, nota));
	}

	public Modulo buscarModulo(String nombre) {
		for (int i = 0; i < modulos.size(); i++) {
			if (modulos.get(i).getNombre().equalsIgnoreCase(nombre)) {
				return modulos.get(i);
			}
		}
		return null;
	}

	@Override
	public String toString() {
		return "Alumno{" + "nif='" + nif + '\'' + ", nombre='" + nombre + '\'' + ", apellido='" + apellido + '\''
				+ ", fecha=" + fecha + ", ciclo=" + ciclo + ", repetidor=" + repetidor + ", modulos=" + modulos + '}';
	}
}
