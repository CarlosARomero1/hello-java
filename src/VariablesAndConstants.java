public class VariablesAndConstants {

    public static void main(String[] args) {
      // Variables
      String name = "Brais" ;
      System.out.println(name);
     name = "Mouredev";
        System.out.println(name);
     //name  = 37; Error(no podemos cambiar el tipo de dato)
      int age = 37;
      System.out.println(age);

      var email = "mouredev@gmail.com";
        System.out.println(email);

      //constantes
        final String EMAIL = "mouredev@gmail.com";
        // EMAIL = "brais@gmail.com" es constante
        System.out.println(EMAIL);
    }
}
