package principal;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import excepciones.NivelAccesoException;
import modelo.Tarjeta;
import util.Util;

public class Principal {

	public static void main(String[] args) {
		Map<String, Tarjeta> tarjetas = new HashMap<>();
		int opcion = 0;

		do {
			opcion = menu();

			switch (opcion) {
			case 1:
				registrar(tarjetas);
				break;
			case 2:
				VerificarAcesso(tarjetas);
				break;
			case 3:
				revocar(tarjetas);
				break;
			case 4:
				mostrarTarjetas(tarjetas);
				break;

			case 5:
				System.out.println("¡Hasta luego!");
				break;
			default:
				System.out.println("Opción no válida.");
			}

		} while (opcion != 5);

	}

	private static int menu() {
		System.out.println("1.Registrar tarjetas");
		System.out.println("2.Verificar acceso");
		System.out.println("3.Revocar tarjeta");
		System.out.println("4.Mostrar todas las tarjetas registradas");
		return Util.leerInt("Elige una opción:", 1, 4);
	}

	private static void mostrarTarjetas(Map<String, Tarjeta> tarjetas) {
		
		if (tarjetas.isEmpty()) {
			System.out.println("No hay tarjetas que mostrar");
		}
		Iterator<Map.Entry<String, Tarjeta>> it = tarjetas.entrySet().iterator();
		while (it.hasNext()) {
		    Map.Entry<String, Tarjeta > entry = it.next();
		    String cod = entry.getKey();
		    Tarjeta t = entry.getValue();
		    System.out.println(cod + " -> " + t);
		}

	}

	private static void revocar(Map<String, Tarjeta> tarjetas) {
		System.out.println("-----Revocar tarjeta-----");
		
		String cod = Util.introducirCadena("Introduce el codigo de la tarjeta: ");
		Tarjeta tarjeta = tarjetas.get(cod);
		tarjetas.remove(cod);
		System.out.println("tarjeta eliminada");

	}

	private static void VerificarAcesso(Map<String, Tarjeta> tarjetas) {
		System.out.println("-----Verificación de acceso-----");
		
		String cod = Util.introducirCadena("Introduce el codigo de la tarjeta: ");
		Tarjeta tarjeta = tarjetas.get(cod);
		
		 if (tarjeta == null) {
		        System.out.println("Acceso denegado: Tarjeta no registrada.");
		    }
		 int nivelRequerido = Util.leerInt("Introduce el nivel de acceso requerido de la zona (1-5): ", 1, 5);
		    
		    if (tarjeta.getNivelAcceso() >= nivelRequerido) {
		        System.out.println("Acceso permitido");
		    } else {
		        System.out.println("Acceso denegado");
		    }

	}

	private static void registrar(Map<String, Tarjeta> tarjetas) {
		System.out.println("-----Registro de tarjetas-----");

		String codigo = Util.introducirCadena("Introduce el codigo de la tarjeta: ");
		String nombre = Util.introducirCadena("Introduce el nombre del empleado: ");
		String departamento = Util.introducirCadena("Introduce el departamento: ");
		int nivelAcceso = 0;
		do {
			try {
				nivelAcceso = Util.leerInt("Introduce el nivel de acceso: ");
				Tarjeta.nivelAcceso(nivelAcceso);
				Tarjeta tarjeta = new Tarjeta(codigo, nombre, departamento, nivelAcceso);
				tarjetas.put(codigo, tarjeta);
				System.out.println("Tarjeta registrada correctamente.");
			} catch (NivelAccesoException e) {
				System.out.println(e.getMessage());
			}
		} while (nivelAcceso < 0 || nivelAcceso > 5);

	}

}
