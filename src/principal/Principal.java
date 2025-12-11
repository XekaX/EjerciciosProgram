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
                    nuevoProfesor(profesores);
                    break;
                case 2:
                    anadirPublicacion(profesores);
                    break;
                case 3:
                    librosGalardonados(profesores);
                    break;
                case 4:
                    listadoDepartamentos(profesores);
                    break;
                case 5:
                    listarProfes(profesores);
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

    private static void nuevoProfesor(HashMap<String, Profesor> profesores2) {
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

    private static void anadirPublicacion(HashMap<String, Profesor> profesores2) {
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

    private static void librosGalardonados(HashMap<String, Profesor> profesores2) {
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

    private static void listadoDepartamentos(HashMap<String, Profesor> profesores2) {

        //  lista de profesores con publicaciones
        HashMap<String, ArrayList<Profesor>> mapa = new HashMap<>();

        // rellenar mapa
        for (Profesor p : profesores2.values()) {

            if (p.getPublicaciones().isEmpty()) {
                // si no hay publicaciones no se mete
                continue;
            }

            String dept = p.getDepartamento();

            mapa.putIfAbsent(dept, new ArrayList<>());
            mapa.get(dept).add(p);
        }

        if (mapa.isEmpty()) {
            System.out.println("Aún no existen publicaciones de ningún profesor.");
            return;
        }

        // ordenar
        for (ArrayList<Profesor> lista : mapa.values()) {

            lista.sort((p1, p2) -> {
                int diff = Integer.compare(
                    p2.getPublicaciones().size(),
                    p1.getPublicaciones().size()
                );

                if (diff != 0) return diff;

                return p1.getNombre().compareToIgnoreCase(p2.getNombre());
            });
        }

        // mostrar
        for (String dept : mapa.keySet()) {
            System.out.println("\nDepartamento: " + dept);

            for (Profesor p : mapa.get(dept)) {
                System.out.println("  " + p.getNombre() +
                                   " -> " + p.getPublicaciones().size() + " publicaciones");
            }
        }
    }


    private static void listarProfes(HashMap<String, Profesor> profesores2) {
        profesores.values().forEach(System.out::println);
    }

    private static boolean validarEmail(String email) {
        if(email == null) return false;
        return email.matches("^[a-zA-Z0-9._]+@[a-zA-Z]+\\.[a-zA-Z]+$");
    }
}
