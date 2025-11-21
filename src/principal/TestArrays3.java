package principal;

import modelo.Articulo;

public class TestArrays3 {

	public static void main(String[] args) {
		 Articulo[] inventario = {
		            new Articulo(null, 499.99, 3),
		            new Articulo("Los odiosos ocho", 10.99, 4),
		            new Articulo("Mancuerna", 15.99, 6)
		        };
		
		 for(int i=0; i < inventario.length-1; i++) {
			 for(int j = 0; j < inventario.length - i -1; j++) {
				 if(inventario[j].getNombre()==null) {
					 Articulo orden = inventario[j];
					 inventario[j] = inventario[j + 1];
					 inventario[j + 1] = orden;
					 
				 }
			 }
		 }
		 for (Articulo inv:inventario) {
			 System.out.println(inv.toString());
		 }

	}

}
