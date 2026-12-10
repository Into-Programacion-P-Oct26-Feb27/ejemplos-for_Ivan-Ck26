/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete01;

/**
 *
 * @author reroes
 */
public class Ejemplo012 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        int suma5 = 0;
        int suma3 = 0;

        System.out.println("Ciclo con incremente de contador de 5 en 5");

        for (int i = 0; i < 10; i += 5) {
            suma5 += i;
            String linea = String.format("Valor i: %d | Acumulado (5 en 5): %d", i, suma5);
            System.out.println(linea);
        }

        System.out.println(String.format("Suma total del ciclo de 5 en 5: %d\n", suma5));

        System.out.println("Ciclo con incremente de contador de 3 en 3");

        for (int i = 0; i < 10; i += 3) {
            suma3 += i;
            String linea = String.format("Valor i: %d | Acumulado (3 en 3): %d", i, suma3);
            System.out.println(linea);
        }

        System.out.println(String.format("Suma total del ciclo de 3 en 3: %d\n", suma3));

        int sumaTotal = suma5 + suma3;
        String resumen = String.format(
                "Suma de los dos ciclos (%d + %d) = %d",
                suma5, suma3, sumaTotal
        );
        System.out.println(resumen);

    }

}
