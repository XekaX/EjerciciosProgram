package prinicipal;

import java.util.ArrayList;

import modelo.LigaSports;
import util.Util;

public class Principal {

	static LigaSports liga = new LigaSports();

	public static void main(String[] args) {

		int opc;

		do {
			mostrarMenu();
			opc = Util.leerInt("Elige una opción: ", 0, 10);

			switch (opc) {
			case 0:
				añadirCompetidor();
				break;
			case 1:
				listarCompetidores();
				break;
			case 2:
				actualizarCompetidor();
				break;
			case 3:
				eliminarCompetidor();
				break;
			case 4:
				registrarPartidas();
				break;
			case 5:
				listarPartidas();
				break;
			case 6:
				actualizarPartidas();
				break;
			case 7:
				eliminarRegistro();
				break;
			case 8:
				eliminarVariosCompetidores();
				break;
			case 9:
				compararRegistros();
				break;
			case 10:
				System.out.println("¡Adiós!");
				break;
			default:
				System.out.println("Opción no válida.");
			}

		} while (opc != 10);
	}

	// ===========================
	// MENÚ
	// ===========================
	private static void mostrarMenu() {
		System.out.println("\n=== MENÚ LIGA ESPORTS ===");
		System.out.println("0 - Añadir competidor");
		System.out.println("1 - Listar competidores");
		System.out.println("2 - Actualizar competidor");
		System.out.println("3 - Eliminar competidor");
		System.out.println("4 - Registrar partidas ganadas");
		System.out.println("5 - Listar partidas ganadas");
		System.out.println("6 - Actualizar partidas ganadas");
		System.out.println("7 - Eliminar registro de partidas");
		System.out.println("8 - Eliminar varios competidores");
		System.out.println("9 - Comparar registros (Iterator)");
		System.out.println("10 - Salir");
	}

	private static void añadirCompetidor() {
		String nombre = Util.introducirCadena("Introduce el nombre del competidor: ");
		liga.añadirCompetidor(nombre);
	}

	private static void listarCompetidores() {
		liga.listarCompetidores();
	}

	private static void actualizarCompetidor() {
		String antiguo = Util.introducirCadena("Nombre antiguo: ");
		String nuevo = Util.introducirCadena("Nombre nuevo: ");
		liga.actualizarCompetidor(antiguo, nuevo);
	}

	private static void eliminarCompetidor() {
		String nombre = Util.introducirCadena("Nombre a eliminar: ");
		liga.eliminarCompetidor(nombre);
	}

	private static void eliminarVariosCompetidores() {
		ArrayList<String> lista = new ArrayList<>();
		System.out.println("Introduce nombres a eliminar (escribe FIN para terminar):");
		while (true) {
			String nombre = Util.introducirCadena();
			if (nombre.equalsIgnoreCase("FIN"))
				break;
			lista.add(nombre);
		}
		liga.eliminarCompetidores(lista);
	}

	private static void registrarPartidas() {
		String competidor = Util.introducirCadena("Nombre del competidor: ");
		int cantidad = Util.leerInt("Número de partidas ganadas: ");
		liga.registrarPartidas(competidor, cantidad);
	}

	private static void listarPartidas() {
		liga.listarPartidas();
	}

	private static void actualizarPartidas() {
		String competidor = Util.introducirCadena("Competidor: ");
		int nuevas = Util.leerInt("Nuevas partidas ganadas: ");
		liga.actualizarPartidas(competidor, nuevas);
	}

	private static void eliminarRegistro() {
		String competidor = Util.introducirCadena("Competidor cuyo registro quieres eliminar: ");
		liga.eliminarRegistro(competidor);
	}

	private static void compararRegistros() {
		boolean resultado = liga.compararRegistros();
		System.out.println("¿Todos los competidores tienen registro de partidas? → " + resultado);
		if (!resultado) {
			System.out.println("Ejemplo correcto: devuelve FALSE si falta algún registro.");
		}
	}
}