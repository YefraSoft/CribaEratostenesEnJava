package src;
import java.util.Scanner;
import java.util.stream.Collectors;

import src.algorithms.SieveOfEratos;
import src.services.PrimeService;

public class main {

    /**
     * Método principal de la aplicación.
     * @param args argumentos de línea de comandos
     */
    public static void main(String[] args) {

        SieveOfEratos algorithm = new SieveOfEratos();
        PrimeService primer = new PrimeService(algorithm);

        Scanner sc = new Scanner(System.in);
        int limit = 0;

        System.out.print("Ingrese el límite (mayor a 1): ");
        limit = sc.nextInt();

        System.out.println("[ " + primer.getPrimes(limit).stream()
                .map(String::valueOf)
                .collect(Collectors.joining(", ")) + " ]");
        sc.close();
    }

}
