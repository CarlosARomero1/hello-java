import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class StructuresExercises {

    public static void main(String[] args) {

        // 1. Crea un Array con 5 valores e imprime su longitud.
        String[] fruits = { "manzana", "plÃ¡tano", "naranja", "uva", "pera" };
        System.out.println("Array de frutas: " + java.util.Arrays.toString(fruits));
        System.out.println("Longitud del array: " + fruits.length);

        // 2. Modifica uno de los valores del Array e imprime el valor del indice antes
        // y despues de modificarlo.
        System.out.println("\nAntes de modificar:");
        System.out.println("Valor en indice 2: " + fruits[2]);

        fruits[2] = "melocoton";

        System.out.println("Despues de modificar:");
        System.out.println("Valor en indice 2: " + fruits[2]);
        System.out.println("Array completo: " + java.util.Arrays.toString(fruits));


        ArrayList<String> cities = new ArrayList<>();
        System.out.println("\nArrayList vaco creado. TamaÃ±o: " + cities.size());

        // 4. AÃ±ade 4 valores al ArrayList y elimina uno a continuacion.
        cities.add("Madrid");
        cities.add("Barcelona");
        cities.add("Valencia");
        cities.add("Sevilla");
        System.out.println("ArrayList despues de añadir 4 ciudades: " + cities);
        System.out.println("TamaÃ±o: " + cities.size());

        cities.remove("Barcelona");
        System.out.println("ArrayList despues de eliminar Barcelona: " + cities);
        System.out.println("Tamaño: " + cities.size());

        // 5. Crea un HashSet con 2 valores diferentes.
        HashSet<String> colors = new HashSet<>();
        colors.add("rojo");
        colors.add("azul");
        System.out.println("\nHashSet con 2 colores: " + colors);
        System.out.println("Tamaño: " + colors.size());

        // 6. A{ade un nuevo valor repetido y otro sin repetir al HashSet.
        colors.add("rojo");
        colors.add("verde");
        System.out.println("HashSet despuÃ©s de intentar aÃ±adir 'rojo' (repetido) y 'verde' (nuevo): " + colors);
        System.out.println("Tamaño: " + colors.size());

        // 7. Elimina uno de los elementos del HashSet.
        colors.remove("azul");
        System.out.println("HashSet despues de eliminar 'azul': " + colors);
        System.out.println("Tamaño: " + colors.size());

        // 8. Crea un HashMap donde la clave sea un nombre y el valor el numero de
        // telefono. AÃ±ade tres contactos.
        HashMap<String, String> phoneBook = new HashMap<>();
        phoneBook.put("Brais", "123-456-789");
        phoneBook.put("Moure", "987-654-321");
        phoneBook.put("MoureDev", "555-123-456");
        System.out.println("\nAgenda de telefonos: " + phoneBook);
        System.out.println("Tamaño: " + phoneBook.size());

        // 9. Modifica uno de los contactos y elimina otro.
        System.out.println("Telefono de Brais antes: " + phoneBook.get("Brais"));
        phoneBook.put("Brais", "111-222-333");
        System.out.println("Telefono de Brais despues: " + phoneBook.get("Brais"));

        phoneBook.remove("Moure");
        System.out.println("Agenda despues de eliminar a Moure: " + phoneBook);
        System.out.println("Tamaño: " + phoneBook.size());

        // 10. Dado un Array, transformalo en un ArrayList, a continuacion en un HashSet
        // y finalmente en un HashMap con clave y valor iguales.

        // Array inicial
        String[] languages = { "Java", "Python", "JavaScript", "Java", "Kotlin", "Python" };
        System.out.println("Array original: " + java.util.Arrays.toString(languages));

        // Array a ArrayList
        ArrayList<String> languagesList = new ArrayList<>();
        for (String language : languages) {
            languagesList.add(language);
        }
        System.out.println("ArrayList: " + languagesList);
        System.out.println("Tamaño ArrayList: " + languagesList.size());

        // ArrayList a HashSet (elimina duplicados)
        HashSet<String> languagesSet = new HashSet<>(languagesList);
        System.out.println("HashSet (sin duplicados): " + languagesSet);
        System.out.println("Tamaño HashSet: " + languagesSet.size());

        // HashSet a HashMap (clave y valor iguales)
        HashMap<String, String> languagesMap = new HashMap<>();
        for (String language : languagesSet) {
            languagesMap.put(language, language);
        }
        System.out.println("HashMap (clave = valor): " + languagesMap);
        System.out.println("Tamaño HashMap: " + languagesMap.size());

        // Ejemplos adicionales de operaciones
        System.out.println("\n=== OPERACIONES ADICIONALES ===");

        // Verificar si contiene elementos
        System.out.println("¿El ArrayList contiene 'Java'? " + languagesList.contains("Java"));
        System.out.println("¿El HashSet contiene 'PHP'? " + languagesSet.contains("PHP"));
        System.out.println("¿El HashMap contiene la clave 'Python'? " + languagesMap.containsKey("Python"));

        // Obtener valores
        System.out.println("Primer elemento del ArrayList: " + languagesList.getFirst());
        System.out.println("ultimo elemento del ArrayList: " + languagesList.getLast());
        System.out.println("Valor de 'Java' en el HashMap: " + languagesMap.get("Java"));

        // Verificar si esta vacio
        System.out.println("esta vacio el ArrayList? " + languagesList.isEmpty());
        System.out.println("esta vacio el HashSet? " + languagesSet.isEmpty());
        System.out.println("esta vacio el HashMap? " + languagesMap.isEmpty());
    }
}