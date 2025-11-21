package principal;

import modelo.Articulo;

public class TestArrays4 {

	public static void main(String[] args) {
		Articulo[] inventario = {
	            new Articulo("Ps5", 499.99, 3),
	            new Articulo("Los odiosos ocho", 10.99, 4),
	            new Articulo("Mancuerna", 15.99, 6)
	        };
		
		 int posMax = -1;
		    int posMin = -1;

		    double max = Double.MIN_VALUE;
		    double min = Double.MAX_VALUE;

		    
		    for (int i = 0; i < inventario.length; i++) {
		        if (inventario[i] != null) {

		            double precio = inventario[i].getPrecio();

		            if (precio > max) {
		                max = precio;
		                posMax = i;
		            }

		            if (precio < min) {
		                min = precio;
		                posMin = i;
		            }
		        }
		    }

		   
		    if (posMax != -1 && posMin != -1) {
		        Articulo temp = inventario[posMax];
		        inventario[posMax] = inventario[posMin];
		        inventario[posMin] = temp;
		    }

		    // Mostrar resultado
		    for (Articulo a : inventario) {
		        System.out.println(a);
		    }

	}

}
