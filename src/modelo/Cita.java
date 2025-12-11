package modelo;

import java.time.LocalDate;

public class Cita {

	private String dniPretendiente;
	private LocalDate fecha;
	private boolean resultado;

	// Constructor original
	public Cita(String dniPretendiente, LocalDate fecha, boolean resultado) {
		this.dniPretendiente = dniPretendiente;
		this.fecha = fecha;
		this.resultado = resultado;
	}

	// Nuevo constructor para crear citas por defecto
	public Cita(String dniPretendiente, LocalDate fecha) {
		this.dniPretendiente = dniPretendiente;
		this.fecha = fecha;
		this.resultado = false;
	}

	public String getDniPretendiente() {
		return dniPretendiente;
	}

	public void setDniPretendiente(String dniPretendiente) {
		this.dniPretendiente = dniPretendiente;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}

	public boolean isResultado() {
		return resultado;
	}

	public void setResultado(boolean resultado) {
		this.resultado = resultado;
	}

	@Override
	public String toString() {
		return "Cita [dniPretendiente=" + dniPretendiente + ", fecha=" + fecha + ", resultado=" + resultado + "]";
	}
}
