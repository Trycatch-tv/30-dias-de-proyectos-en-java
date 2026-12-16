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

        System.out.print(suma);

        teclado.close();
    }
}
