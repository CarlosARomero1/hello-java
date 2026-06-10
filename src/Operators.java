public class Operators {
    public static void main(String[] args) {
        // Operadores aritméticos
var a = 5 ;
var b = 3 ;
        System.out.println("a + b = " + (a + b)); // Suma
        System.out.println("a - b = " + (a - b)); // Resta
        System.out.println("a * b = " + (a * b)); // Multiplicación
        System.out.println("a / b = " + (a / b)); // División


        // Operadores de asignación
       a=b ;
       System.out.println(a);

       a = b * 2 ;
       System.out.println(a);

       a += 1 ; // Equivale  a = a + 1
         System.out.println(a);
         a -= 2 ; // Equivale a = a - 2
            System.out.println(a);
            a *= 2 ; // Equivale a = a * 3
                System.out.println(a);
                a /= 2 ; // Equivale a = a / 2
                    System.out.println(a);

                    // Operadores de comparación
                    System.out.println("a == b: " + (a == b)); // Igualdad
                    System.out.println("a != b: " + (a != b)); // Desigual
                    System.out.println("a > b: " + (a > b)); // Mayor que
                    System.out.println("a < b: " + (a < b)); // Menor
                    System.out.println("a >= b: " + (a >= b)); // Mayor o igual
                    System.out.println("a <= b: " + (a <= b)); // Menor

        // Operadores lógicos
        System.out.println(true && true);
        System.out.println(true && false);
        System.out.println(false && true);
        System.out.println(false && false);

        System.out.print(3 > 2 && 5 == 2);

        System.out.println(true || true);
        System.out.println(true || false);
        System.out.println(false || true);
        System.out.println(false || false);
        System.out.print(3 > 2 || 5 == 2);

        // Operador de negación
        System.out.println(!true); // false
        System.out.println(!false); // true

        System.out.print(!(3 > 2) || 5 == 2);

        //Operadores Unarios
        System.out.println(+b);
        System.out.println(-b);
        System.out.println(++b);
        System.out.println(b++);
        System.out.println(--b);
        System.out.println(b--);


    }
}
