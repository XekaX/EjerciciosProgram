package modelo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

public class LigaSports {

    private ArrayList<String> competidores;
    private HashMap<String, Integer> partidasGanadas;

    public LigaSports() {
        this.competidores = new ArrayList<>();
        this.partidasGanadas = new HashMap<>();
    }

    public void añadirCompetidor(String nombre) {
        if (!competidores.contains(nombre)) {
            competidores.add(nombre);
            System.out.println("Competidor añadido.");
        } else {
            System.out.println("El competidor ya existe.");
        }
    }

    public void listarCompetidores() {
        System.out.println("=== COMPETIDORES ===");
        for (String c : competidores) {
            System.out.println(c);
        }
    }

    public void actualizarCompetidor(String antiguo, String nuevo) {
        int pos = competidores.indexOf(antiguo);
        if (pos != -1) {
            competidores.set(pos, nuevo);
            System.out.println("Nombre actualizado.");
        } else {
            System.out.println("El competidor no existe.");
        }
    }

    public void eliminarCompetidor(String nombre) {
        if (competidores.remove(nombre)) {
            System.out.println("Competidor eliminado.");
        } else {
            System.out.println("No existe.");
        }
    }

    public void eliminarCompetidores(ArrayList<String> nombres) {
        for (String n : nombres) {
            competidores.remove(n);
        }
        System.out.println("Competidores eliminados.");
    }
    public void registrarPartidas(String competidor, int cantidad) {
        partidasGanadas.put(competidor, cantidad);
        System.out.println("Registro insertado/actualizado.");
    }

    public void listarPartidas() {
        System.out.println("=== PARTIDAS GANADAS ===");
        for (String nombre : partidasGanadas.keySet()) {
            System.out.println(nombre + " → " + partidasGanadas.get(nombre));
        }
    }

    public void actualizarPartidas(String competidor, int nuevas) {
        if (partidasGanadas.containsKey(competidor)) {
            partidasGanadas.put(competidor, nuevas);
            System.out.println("Partidas actualizadas.");
        } else {
            System.out.println("Ese competidor no tiene registro.");
        }
    }

    public void eliminarRegistro(String competidor) {
        if (partidasGanadas.remove(competidor) != null) {
            System.out.println("Registro eliminado.");
        } else {
            System.out.println("No existía registro.");
        }
    }
    public boolean compararRegistros() {
    	Iterator<String> itCompetidores = competidores.iterator();

        while (itCompetidores.hasNext()) {
            String jugador = itCompetidores.next();
            boolean encontrado = false;

            // Creamos un nuevo iterator del HashMap para cada competidor
            Iterator<String> itMapa = partidasGanadas.keySet().iterator();
            while (itMapa.hasNext()) {
                String key = itMapa.next();
                if (key.equals(jugador)) {
                    encontrado = true;
                    break;
                }
            }

            if (!encontrado) {
                return false; // Si algún jugador no tiene registro
            }
        }

        return true; // Todos los jugadores están en el HashMap
    }

   }
