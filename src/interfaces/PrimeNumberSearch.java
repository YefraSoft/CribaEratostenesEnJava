package src.interfaces;

import java.util.List;

/**
 * Interfaz para la búsqueda de números primos.
 */
public interface PrimeNumberSearch {

    /**
     * Busca números primos hasta el límite especificado.
     * @param limit límite superior para la búsqueda
     * @return lista de números primos
     */
    public List<Integer> find(int limit);

}
