package modelo;

import java.time.LocalDate;
import java.util.ArrayList;

public class Pretendiente extends Persona{
	   private Genero generoBuscado;
	    private ArrayList<Cita> citas; // Lista de citas

	    public Pretendiente(String dni, String nombre, LocalDate fechaNacimiento, Genero genero, String localidad, Genero generoBuscado) {
	        super(dni, nombre, fechaNacimiento, genero, localidad);
	        this.generoBuscado = generoBuscado;
	        this.citas = new ArrayList<>();
	    }


	    public Genero getGeneroBuscado() {
	        return generoBuscado;
	    }

	    public void setGeneroBuscado(Genero generoBuscado) {
	        this.generoBuscado = generoBuscado;
	    }

	    public ArrayList<Cita> getCitas() {
	        return citas;
	    }

	    public void añadirCita(Cita c) {
	        citas.add(c);
	    }

	    @Override
	    public String toString() {
	        return super.toString() + ", Busca: " + generoBuscado + ", Citas: " + citas.size();
	    }
}
