import java.util.ArrayList;

public class Lists {

    public static void main(String[] args) {

        // Declaracion y creacion
        ArrayList<String> names = new ArrayList<>();
        var numbers = new ArrayList<Integer>();

        // Tamaño

        System.out.println(names.size());

        // Insercion

        names.add("Brais");
        names.add("Moure");
        names.add("MoureDev");
        System.out.println(names.size());

        // Acceso

        System.out.println(names.getFirst());
        System.out.println(names.get(1));
        System.out.println(names.getLast());

        // Modificacion

        names.set(2, "mouredev@gmail.com");
        System.out.println(names.getLast());

        // Eliminacion

        names.remove(2);
        // System.out.println(names.get(2)); // Error
        System.out.println(names.size());

        // Busqueda

        System.out.println(names.contains("Brais"));
        System.out.println(names.contains("mouredev@gmail.com"));

        // Limpieza

        names.add("Brais");
        System.out.println(names);
        names.clear();
        System.out.println(names.size());

    }
}