import java.util.Scanner;

public class LectorConsola {
    Scanner scanner;

    public LectorConsola() {
        scanner = new Scanner(System.in);
    }

    public String leerLinea() {
        return scanner.nextLine();
    }

    public int leerEntero() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Por favor, ingrese un número válido.");
            }
        }
    }
}