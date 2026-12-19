package dia02;
import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("ingresa el primer numero : ");
        int numeroUno = teclado.nextInt();
        System.out.print("ingresa el segundo numero: ");
        int numeroDos = teclado.nextInt();

        int suma = numeroUno + numeroDos;
        int resta = numeroUno - numeroDos;
        int producto = numeroUno * numeroDos;
        int division = numeroUno / numeroDos;

        System.out.println("la suma de " + numeroUno + " y " + numeroDos + " es igual a : " + suma);
        System.out.println("la resta de " + numeroUno + " y " + numeroDos + " es igual a " + resta);
        System.out.println("la multiplicacion de " + numeroUno + " y " + numeroDos + " es igual a " + producto);
        System.out.println("la division de " + numeroUno + " y " + numeroDos + " es igual a " + division);

        teclado.close();
    }
}
