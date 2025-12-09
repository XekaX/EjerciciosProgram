package principal;

import util.Util;
import java.util.*;

import modelo.Articulo;
import modelo.Libro;
import modelo.Profesor;
import modelo.Publicacion;

public class Principal {

    static HashMap<String, Profesor> profesores = new HashMap<>();

    public static void main(String[] args) {

        int opc;
        do {
            mostrarMenu();
            opc = Util.leerInt("Opción: ", 1, 6);

            switch(opc) {
                case 1:
                    nuevoProfesor();
                    break;
                case 2:
                    anadirPublicacion();
                    break;
                case 3:
                    librosGalardonados();
                    break;
                case 4:
                    listadoDepartamentos();
                    break;
                case 5:
                    listarProfes();
                    break;
                case 6:
                    System.out.println("Adiós :)");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }

        } while(opc != 6);
    }

    private static void mostrarMenu() {
        System.out.println("\n=== MENÚ GESTIÓN PROFESORES ===");
        System.out.println("1 - Introducir nuevo profesor");
        System.out.println("2 - Añadir publicación");
        System.out.println("3 - Mostrar libros galardonados de un año");
        System.out.println("4 - Mostrar listado por departamento");
        System.out.println("5 - Listado de profesores");
        System.out.println("6 - Salir");
    }

    static void nuevoProfesor() {
        String email = Util.introducirCadena("Email del profesor: ");
        if(!validarEmail(email)) {
            System.out.println("ERROR: Formato de email no válido.");
            return;
        }
        if(profesores.containsKey(email)) {
            System.out.println("ERROR: Ya existe un profesor con ese email.");
            return;
        }
        String nombre = Util.introducirCadena("Nombre: ");
        String dept = Util.introducirCadena("Departamento: ");
        profesores.put(email, new Profesor(email, nombre, dept));
        System.out.println("Profesor añadido correctamente.");
    }

    static void anadirPublicacion() {
        String email = Util.introducirCadena("Email del profesor: ");
        if(!validarEmail(email)) {
            System.out.println("ERROR: Email no válido.");
            return;
        }
        if(!profesores.containsKey(email)) {
            System.out.println("ERROR: Profesor no existe.");
            return;
        }

        Profesor p = profesores.get(email);
        System.out.println("Profesor encontrado: " + p);
        System.out.println("Publicaciones actuales:");
        p.getPublicaciones().forEach(System.out::println);

        char seguir;
        do {
            int tipo = Util.leerInt("Tipo de publicación (1 Libro / 2 Artículo): ", 1, 2);
            String fecha = Util.introducirCadena("Fecha (dd/MM/yyyy): ");
            String titulo = Util.introducirCadena("Título: ");

            if(tipo == 1) {
                String isbn = Util.introducirCadena("ISBN: ");
                boolean premiado = Util.leerChar('S','N') == 'S';
                p.addPublicacion(new Libro(fecha, titulo, isbn, premiado));
            } else {
                String medio = Util.introducirCadena("Medio: ");
                p.addPublicacion(new Articulo(fecha, titulo, medio));
            }

            seguir = Util.leerChar('S','N');
        } while(seguir == 'S');
    }

    static void librosGalardonados() {
        String año = Util.introducirCadena("Año a buscar: ");
        boolean encontrado = false;
        for(Profesor p : profesores.values()) {
            for(Publicacion pub : p.getPublicaciones()) {
                if(pub instanceof Libro l && l.isPremiado() && pub.getFecha().endsWith(año)) {
                    encontrado = true;
                    System.out.println("\nFecha: " + pub.getFecha());
                    System.out.println("Título: " + pub.getTitulo());
                    System.out.println("ISBN: " + l.getIsbn());
                    System.out.println("Profesor: " + p.getNombre());
                    System.out.println("Departamento: " + p.getDepartamento());
                }
            }
        }
        if(!encontrado)
            System.out.println("No hay libros premiados en ese año.");
    }

    static void listadoDepartamentos() {
        HashMap<String, ArrayList<Profesor>> deptMap = new HashMap<>();
        for(Profesor p : profesores.values()) {
            if(p.getPublicaciones().isEmpty()) continue;
            deptMap.computeIfAbsent(p.getDepartamento(), k -> new ArrayList<>()).add(p);
        }
        if(deptMap.isEmpty()) {
            System.out.println("No existen publicaciones aún.");
            return;
        }
        for(String d : deptMap.keySet()) {
            deptMap.get(d).sort(
                Comparator.comparingInt((Profesor x) -> x.getPublicaciones().size()).reversed()
                          .thenComparing(Profesor::getNombre)
            );
        }
        for(String d : deptMap.keySet()) {
            System.out.println("\nDepartamento: " + d);
            for(Profesor p : deptMap.get(d)) {
                System.out.println("  " + p.getNombre() + " -> " + p.getPublicaciones().size() + " publicaciones");
            }
        }
    }

    static void listarProfes() {
        profesores.values().forEach(System.out::println);
    }

    static boolean validarEmail(String email) {
        if(email == null) return false;
        return email.matches("^[a-zA-Z0-9._]+@[a-zA-Z]+\\.[a-zA-Z]+$");
    }
}
