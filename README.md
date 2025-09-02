# Criba de Eratóstenes en Java

## Justificación

Este proyecto implementa la búsqueda de números primos utilizando el algoritmo de la Criba de Eratóstenes. El diseño sigue principios de programación orientada a objetos y buenas prácticas como la separación de responsabilidades y el uso de interfaces para facilitar la extensibilidad.

## Estilo de Programación

- **Orientación a Objetos:** Cada componente tiene una responsabilidad clara. El algoritmo está desacoplado del servicio que lo utiliza.
- **Interfaces:** Se utiliza la interfaz `PrimeNumberSearch` para permitir la implementación de diferentes algoritmos de búsqueda de primos.
- **Inyección de Dependencias:** El servicio `PrimeService` recibe el algoritmo por constructor, facilitando el cambio de implementación.
- **Nombres Descriptivos:** Las variables y métodos tienen nombres que reflejan su propósito.
- **Javadoc:** Todo el código está documentado para facilitar su comprensión y mantenimiento.

## Estructura

- `src/interfaces/PrimeNumberSearch.java`: Interfaz para algoritmos de búsqueda de primos.
- `src/algorithms/SieveOfEratos.java`: Implementación de la Criba de Eratóstenes.
- `src/services/PrimeService.java`: Servicio que utiliza un algoritmo para obtener primos.
- `main.java`: Punto de entrada de la aplicación.

## Ejecución

Compila y ejecuta el archivo `main.java`, pasando el límite superior como argumento o ingresándolo por consola.

---

### 3. Principios SOLID

#### S - Single Responsibility Principle (SRP)

Cada clase tiene una única responsabilidad:

- `SieveOfEratos`: Implementa el algoritmo.
- `PrimeService`: Gestiona la obtención de primos usando un algoritmo.
- `Main`: Orquesta la ejecución.

#### O - Open/Closed Principle (OCP)

El sistema está abierto a extensión (puedes agregar nuevos algoritmos implementando la interfaz) y cerrado a modificación (no necesitas cambiar el servicio).

#### L - Liskov Substitution Principle (LSP)

Cualquier implementación de `PrimeNumberSearch` puede ser usada por `PrimeService` sin alterar su funcionamiento.

#### I - Interface Segregation Principle (ISP)

La interfaz `PrimeNumberSearch` es específica y no obliga a implementar métodos innecesarios.

#### D - Dependency Inversion Principle (DIP)

`PrimeService` depende de la abstracción (`PrimeNumberSearch`), no de una implementación concreta.

**Conclusión:**  
El código cumple con los principios SOLID, lo que facilita su mantenimiento, escalabilidad y comprensión.