import java.util.Scanner;

public class Weihnachtsbaum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Höhe des Baumes eingeben: ");
        int h = sc.nextInt();

        // Baumkrone
        for (int i = 1; i <= h; i++) {
            // Leerzeichen für Symmetrie
            for (int j = 1; j <= h - i; j++) {
                System.out.print(" ");
            }
            // Sterne
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        // Stamm mit 2 Sternchen
        for (int i = 0; i < 2; i++) {           // Höhe des Stammes (2 Zeilen)
            for (int j = 1; j <= h - 1; j++) {  // Leerzeichen für Zentrierung
                System.out.print(" ");
            }
            System.out.println("**");          // Stamm selber
        }
    }
}
