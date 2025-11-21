package principal;

import modelo.Articulo;

public class TestArrays2 {

	public static void main(String[] args) {
		 Articulo[] inventario = {
		            new Articulo("Ps5", 499.99, 3),
		            new Articulo("Los odiosos ocho", 10.99, 4),
		            new Articulo("Mancuerna", 15.99, 6)
		        };
		 String producto;
		  producto = productoMasCaro(inventario);
          System.out.println(producto);
	}
	
	 private static String productoMasCaro(Articulo[] inventario) {
         double max = 0;
         String productMax = null;

       for (int i = 0; i < inventario.length; i++) {
           if (inventario[i] != null && inventario[i].getStock() > 5) {
               if (inventario[i].getPrecio() > max) {
                   max = inventario[i].getPrecio(); // actualizar max
                   productMax = inventario[i].toString();
               }
           }
       }
       return productMax;
   }

}
