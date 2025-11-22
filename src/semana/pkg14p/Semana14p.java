
package semana.pkg14p;

import java.util.*;
import semana.pkg14p.funcional.Operacion;


public class Semana14p {

    public static void main(String[] args) { 
        
        Operacion suma = (a, b) -> a + b;
        Operacion resta = (a, b) -> a - b;

        System.out.println("Suma 5 + 3 = " + suma.aplicar(5, 3));
        System.out.println("Resta 10 - 4 = " + resta.aplicar(10, 4));

        Calculadora calc = new Calculadora();
        int multiplicacion = calc.calcular(7, 2, (x, y) -> x * y);
        System.out.println("Multiplicacion usando lambda como argumento: " + multiplicacion);

        List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6);

        int sumaPares = numeros.stream()
                               .filter(n -> n % 2 == 0)
                               .mapToInt(n -> n)
                               .sum();
        System.out.println("Suma de numeros pares: " + sumaPares);

        // Elevar cada número al cuadrado y mostrarlo
        System.out.println("Numeros al cuadrado:");
        numeros.stream()
               .map(n -> n * n)
               .forEach(n -> System.out.print(n + " "));
        
    }
    
}
