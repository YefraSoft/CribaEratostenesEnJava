package src.algorithms;

import java.util.ArrayList;
import java.util.List;

import src.interfaces.PrimeNumberSearch;

/**
 * Implementación del algoritmo de la Criba de Eratóstenes para encontrar
 * números primos.
 * Esta versión usa una lista dinámica de enteros e itera eliminando múltiplos
 * de cada número primo encontrado.
 * 
 * <p>
 * Nota: Esta implementación es personal, es menos eficiente comparada con otras
 * versiones basadas en
 * arreglos booleanos, la complejidad es: O(n2loglogn)
 * </p>
 */
public class SieveOfEratos implements PrimeNumberSearch {

    /**
     * Busca y devuelve una lista de números primos menores que el límite
     * especificado.
     *
     * @param limit El número máximo (no incluido) hasta donde se buscarán primos.
     * @return Una lista de números primos menores que {@code limit}.
     */
    @Override
    public List<Integer> find(int limit) {
        List<Integer> primes = new ArrayList<>();
        for (int i = 2; i < limit; i++) {
            primes.add(i);
        }

        for (int i = 0; i < primes.size(); i++) {

            dropNumbers(primes, primes.get(i));

        }

        return primes;
    }

    /**
     * Elimina los múltiplos del número primo especificado dentro de la lista.
     *
     * @param primes    Lista de números primos candidatos, que será modificada
     *                  in-place.
     * @param basePrime Número primo base cuyos múltiplos deben eliminarse.
     */
    private void dropNumbers(List<Integer> primes, int basePrime) {
        int multipleFactor = 2;
        int multiple = basePrime * multipleFactor;

        while (multiple <= primes.get(primes.size() - 1)) {
            primes.remove(Integer.valueOf(multiple));
            multipleFactor++;
            multiple = basePrime * multipleFactor;
        }

    }
}
