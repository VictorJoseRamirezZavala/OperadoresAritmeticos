package operadoresaritmeticos;
public class OperadoresAritmeticos {

    public static void main(String[] args) {

        int a = 15;
        int b = 4;

        // Operaciones básicas
        int suma = a + b;             // 19
        int resta = a - b;            // 11
        int multiplicacion = a * b;   // 60
        int division = a / b;         // 3 (división entera)
        int modulo = a % b;           // 3 (resto de 15/4)

        System.out.println("Suma: " + suma);
        System.out.println("Resta: " + resta);
        System.out.println("Multiplicación: " + multiplicacion);
        System.out.println("División: " + division);
        System.out.println("Módulo: " + modulo);
    }
}
