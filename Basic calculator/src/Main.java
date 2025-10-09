import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

public class Main {
    static void main(String[] args) {
        /*generando un numero aleatorio*/
        int Number_magic = ThreadLocalRandom.current().nextInt(1,10);

        Scanner sc = new Scanner(System.in);
        int Numer_played;

        do {
            System.out.println("intenta adivinar el numero que estoy pensando: ");
            Numer_played = sc.nextInt();
            if (Numer_played > Number_magic) {
                System.out.println("No has adivinado el numero que estoy pensando.");
        } else if (Numer_played < Number_magic) {
                System.out.println("No has adivinado el numero que estoy pensando.");
            }
        }while (Number_magic != Numer_played); {
            System.out.println("has acertado el numero, el numero que estaba pensando es: "+Number_magic);
        }
    }
}
