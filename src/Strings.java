public class Strings {
    public static void main(String[] args) {
        // cadenas de texto
        String name = "Brais";
        var surname = new String("Moure");
        // Operaciones basicas
        // Concatenación
        System.out.println(name + " " + surname);
        // Longitud
        System.out.println(name.length());
        // Obtener caracter
        System.out.println(name.charAt(name.length() - 1));

        // Subcadena
        System.out.println(name.substring(2));
        System.out.println(name.substring(1, 3));

        //Mayusculas y minusculas
        System.out.println(name.toUpperCase());
        System.out.println(name.toLowerCase());
        System.out.println(name);

        // Comprobar si contiene
        System.out.println("Hola, Java ".contains("Brais"));
        System.out.println("Hola, Java ".contains("ava"));

        // Comparacion
        System.out.println(name.equals("Brais"));
        System.out.println(name.equals("brais"));
        System.out.println(name.equalsIgnoreCase("brais"));

        // Trim (eliminar espacios en blanco)
        System.out.println("   Hola, me llamo Brais !   ".trim());
    // Reemplazar
        System.out.println("Hola, me llamo Brais !".replace("Brais", "Moure"));

        // Formateo
        var age = 37;
         System.out.println(String.format("Hola, %s. Tengo %d", name, age ));

            }
    }

