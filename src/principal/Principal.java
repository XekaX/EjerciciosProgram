package principal;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

import modelo.Cita;
import modelo.Empleado;
import modelo.Genero;
import modelo.Persona;
import modelo.Pretendiente;
import util.Util;

public class Principal {

    public static void main(String[] args) {
        Map<String, Persona> personas = new TreeMap<>();
        ArrayList<Cita> citas = new ArrayList<>();
        
        int opcion;

        do {
            opcion = menu();

            switch (opcion) {
                case 1:
                    alta(personas);
                    break;
                case 2:
                    gestionarCitas(personas);
                    break;
                case 3:
                    listadoCitasExitosas(personas);
                    break;
                case 4:
                    System.out.println("¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 4); // Ahora 4 es salir

    }

    private static void listadoCitasExitosas(Map<String, Persona> personas) {
    	Map<String, Integer> exitosPorLocalidad = new TreeMap<>();

        for (Persona per : personas.values()) {
            if (per instanceof Pretendiente) {
                Pretendiente p = (Pretendiente) per;
                int exitos = 0;
                for (Cita c : p.getCitas()) {
                    if (c.isResultado()) exitos++;
                }

                exitosPorLocalidad.put(p.getLocalidad(),
                        exitosPorLocalidad.getOrDefault(p.getLocalidad(), 0) + exitos);
            }
        }

        System.out.println("\nCitas exitosas por localidad:");
        for (String loc : exitosPorLocalidad.keySet()) {
            System.out.println(loc + ": " + exitosPorLocalidad.get(loc) + " cita(s) exitosa(s)");
        }
    }

	private static void gestionarCitas(Map<String, Persona> personas) {
    	String dni = Util.introducirCadena("Introduce el DNI del pretendiente: ");
        
        if (!personas.containsKey(dni) || !(personas.get(dni) instanceof Pretendiente)) {
            System.out.println("No existe un pretendiente con ese DNI.");
            return;
        }

        Pretendiente p = (Pretendiente) personas.get(dni);
        System.out.println("\nPretendiente encontrado: " + p);
        System.out.println("Citas actuales:");
        for (Cita c : p.getCitas()) {
            System.out.println(c);
        }

        int opcion;
        do {
            System.out.println("\n1. Establecer nueva cita");
            System.out.println("2. Evaluar cita");
            System.out.println("3. Volver al menú principal");
            opcion = Util.leerInt("Elige opción:", 1, 3);

            switch (opcion) {
                case 1:
                    nuevaCita(p, personas);
                    break;
                case 2:
                    evaluarCita(p, personas);
                    break;
                case 3:
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 3);
    }

	private static void evaluarCita(Pretendiente p, Map<String, Persona> personas) {
		if (p.getCitas().isEmpty()) {
            System.out.println("No hay citas para evaluar.");
            return;
        }
        System.out.println("Introduce la fecha de la cita: ");
        LocalDate fecha = Util.leerFechaDMA();
        Cita cita = null;

        for (Cita c : p.getCitas()) {
            if (c.getFecha().equals(fecha)) {
                cita = c;
                break;
            }
        }

        if (cita == null) {
            System.out.println("No se encontró ninguna cita en esa fecha.");
            return;
        }

        System.out.println("Introduce el resultado de la cita (true=éxito, false=fracaso): ");
        boolean resultado = Util.esBoolean();
        cita.setResultado(resultado);

        // Actualizamos la cita en la pareja
        String dniPareja = cita.getDniPretendiente();
        if (personas.containsKey(dniPareja) && personas.get(dniPareja) instanceof Pretendiente) {
            Pretendiente pareja = (Pretendiente) personas.get(dniPareja);
            for (Cita c : pareja.getCitas()) {
                if (c.getFecha().equals(fecha) && c.getDniPretendiente().equals(p.getDni())) {
                    c.setResultado(resultado);
                    break;
                }
            }
        }

        System.out.println("Resultado de la cita registrado correctamente.");
		
	}

	private static void nuevaCita(Pretendiente p, Map<String, Persona> personas) {
		System.out.println("Pretendientes disponibles del género buscado: " + p.getGeneroBuscado());

        for (Persona per : personas.values()) {
            if (per instanceof Pretendiente && per.getGenero() == p.getGeneroBuscado() && !per.getDni().equals(p.getDni())) {
                System.out.println(per.getDni() + " - " + per.getNombre());
            }
        }

        String dniPareja = Util.introducirCadena("Introduce el DNI del pretendiente elegido: ");

        if (!personas.containsKey(dniPareja) || !(personas.get(dniPareja) instanceof Pretendiente)) {
            System.out.println("DNI no válido.");
            return;
        }

        Pretendiente pareja = (Pretendiente) personas.get(dniPareja);
        if (pareja.getGenero() != p.getGeneroBuscado()) {
            System.out.println("El pretendiente elegido no coincide con el género buscado.");
            return;
        }
        
        System.out.println("Introduce la fecha (dd/mm/yyyy");
        LocalDate fecha = Util.leerFechaDMA();

        // Creamos citas usando el constructor de dos parámetros (dni, fecha)
        Cita cita1 = new Cita(dniPareja, fecha);
        Cita cita2 = new Cita(p.getDni(), fecha);

        p.añadirCita(cita1);
        pareja.añadirCita(cita2);

        System.out.println("Cita establecida correctamente entre " + p.getNombre() + " y " + pareja.getNombre());
		
	}

	private static void alta(Map<String, Persona> personas) {
        Genero genero = null;

        System.out.println("-------Alta-------");
        int tipo = Util.leerInt("Introduce 1 para empleado o 2 para pretendiente:", 1, 2);
        String dni = Util.introducirCadena("Introduce el DNI: ");
        
        if (existeDni(personas, dni)) {
            System.out.println("Error: Ya existe una persona con ese DNI en el sistema.");
            return;
        }

        String nombre = Util.introducirCadena("Nombre: ");
        System.out.println("Introduce la fecha de nacimiento: ");
        LocalDate fechaNacimiento = Util.leerFechaDMA();

        String gen = Util.introducirCadena("Introduce su genero (Hombre o Mujer): ");
        while (!gen.equalsIgnoreCase("Hombre") && !gen.equalsIgnoreCase("Mujer")) {
            System.out.println("Tiene que ser Hombre o Mujer");
            gen = Util.introducirCadena();
        }
        if (gen.equalsIgnoreCase("Hombre")) {
            genero = Genero.hombre;
        } else {
            genero = Genero.mujer;
        }

        String localidad = Util.introducirCadena("Introduce la localidad: ");

        if (tipo == 1) { // Empleado
            String cargo = Util.introducirCadena("Introduce el cargo del empleado: ");
            Empleado e = new Empleado(dni, nombre, fechaNacimiento, genero, localidad, cargo, LocalDate.now());
            personas.put(dni, e);
            System.out.println("Empleado dado de alta correctamente.");
        } else { // Pretendiente
            // Pedimos el género buscado y lo convertimos a Genero
            String genBuscado = Util.introducirCadena("Género de la pretendiente buscad@: ");
            Genero generoBuscado;
            if (genBuscado.equalsIgnoreCase("Hombre")) {
                generoBuscado = Genero.hombre;
            } else if (genBuscado.equalsIgnoreCase("Mujer")) {
                generoBuscado = Genero.mujer;
            } else {
                System.out.println("Género no válido, se asigna Hombre por defecto.");
                generoBuscado = Genero.hombre;
            }

            Pretendiente p = new Pretendiente(dni, nombre, fechaNacimiento, genero, localidad, generoBuscado);
            personas.put(dni, p);
            System.out.println("Pretendiente dado de alta correctamente.");
        }
    }

    private static boolean existeDni(Map<String, Persona> personas, String dni) {
        for (Persona p : personas.values()) {
            if (p.getDni().equalsIgnoreCase(dni)) {
                return true;
            }
        }
        return false;    
    }

    private static int menu() {
        System.out.println("1. Introducir nuevo empleado o pretendiente");
        System.out.println("2. Gestionar Cita a un pretendiente");
        System.out.println("3. Listado de citas exitosas");
        System.out.println("4. Salir");
        return Util.leerInt("Elige una opción:", 1, 4);
    }

}
