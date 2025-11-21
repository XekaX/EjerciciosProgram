package principal;

import modelo.*;

public class TestArrays {

    public static void main(String[] args) {

        Articulo[] inventario = {
            new Articulo("Ps5", 499.99, 3),
            new Articulo("Los odiosos ocho", 10.99, 4),
            new Articulo("Mancuerna", 15.99, 6),
            null
        };

        double resultado;

        resultado = sumaDePrecios(inventario);
        System.out.println("Esta es la suma de los productos con stock impar: " + resultado);
    }

    private static double sumaDePrecios(Articulo[] inventario) {
        double total = 0;

        for (int i = 0; i < inventario.length; i++) {
            if (inventario[i] != null && inventario[i].getStock() != 0) {

                if (inventario[i].getStock() % 2 != 0 && inventario[i].getNombre() != null) {
                    total = total + inventario[i].getPrecio();
                }

            }
        }

        return total;
    }
}
