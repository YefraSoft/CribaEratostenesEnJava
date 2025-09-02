package src.services;

import java.util.List;

import src.interfaces.PrimeNumberSearch;

/**
 * Servicio para obtener números primos utilizando un algoritmo específico.
 */
public class PrimeService {

    private PrimeNumberSearch algorithm;

    /**
     * Constructor que recibe el algoritmo de búsqueda de números primos.
     * 
     * @param algorithm instancia de PrimeNumberSearch
     */
    public PrimeService(PrimeNumberSearch algorithm) {
        this.algorithm = algorithm;
    }

    /**
     * Obtiene la lista de números primos hasta el límite especificado.
     * 
     * @param limit límite superior para la búsqueda de primos
     * @return lista de números primos
     */
    public List<Integer> getPrimes(int limit) {
        return algorithm.find(limit);
    }

}
