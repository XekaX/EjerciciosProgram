package principal;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import modelo.Producto;
import util.Util;

public class Principal {

	public static void main(String[] args) {
		 Map<String, Producto> inventario = new HashMap<>();
		    int opcion;

		    do {
		        opcion = menu();

		        switch (opcion) {
		        case 1:
		            registrarProducto(inventario);
		            break;
		        case 2:
		            consultarProducto(inventario);
		            break;
		        case 3:
		            eliminarProducto(inventario);
		            break;
		        case 4:
		            mostrarInventario(inventario);
		            break;
		        case 5:
		            System.out.println("¡Hasta luego!");
		            break;
		        default:
		            System.out.println("Opción no válida");
		        }

		    } while (opcion != 5);
		}

	private static void mostrarInventario(Map<String, Producto> inventario) {
		if (inventario.isEmpty()) {
	        System.out.println("Inventario vacío.");
	        return;
	    }

	    Iterator<Map.Entry<String, Producto>> it = inventario.entrySet().iterator();
	    while (it.hasNext()) {
	        Map.Entry<String, Producto> entry = it.next();
	        System.out.println(entry.getKey() + "->" + entry.getValue());
	    }
	}

	private static void eliminarProducto(Map<String, Producto> inventario) {
		String codigo = Util.introducirCadena("Código del producto a eliminar: ");

	    if (inventario.remove(codigo) != null) {
	        System.out.println("Producto eliminado.");
	    } else {
	        System.out.println("El producto no existe.");
	    }
		
	}

	private static void consultarProducto(Map<String, Producto> inventario) {
		 String codigo = Util.introducirCadena("Introduce el código del producto: ");
		    Producto p = inventario.get(codigo);

		    if (p == null) {
		        System.out.println("Producto no encontrado.");
		    } else {
		        System.out.println(p);
		    }
		
	}

	private static void registrarProducto(Map<String, Producto> inventario) {
		System.out.println("----- Registro de producto -----");

	    String codigo = Util.introducirCadena("Código: ");
	    String nombre = Util.introducirCadena("Nombre: ");
	    float precio = Util.leerFloat("Precio: ");
	    int cantidad = Util.leerInt("Cantidad: ");

	    if (inventario.containsKey(codigo)) {
	        inventario.get(codigo).sumarStock(cantidad);
	        System.out.println("Stock actualizado correctamente.");
	    } else {
	        Producto p = new Producto(codigo, nombre, precio, cantidad);
	        inventario.put(codigo, p);
	        System.out.println("Producto añadido al inventario.");
	    }
		
	}

	private static int menu() {
		System.out.println("1. Registrar producto");
	    System.out.println("2. Consultar producto");
	    System.out.println("3. Eliminar producto");
	    System.out.println("4. Mostrar inventario");
	    System.out.println("5. Salir");
	    return Util.leerInt("Elige una opción:", 1, 5);
	}
}

