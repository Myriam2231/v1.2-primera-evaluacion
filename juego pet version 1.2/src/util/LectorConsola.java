import java.util.Scanner;

public class LectorConsola {
    private static Scanner scanner = new Scanner(System.in);

    public static String leerString() {
        return scanner.nextLine();
    }

    public static int leerEntero() {
        int ok = 0;
        do {
            try {
                Integer.parseInt(scanner.nextLine());
                ok = 1;
            } catch (NumberFormatException e) {
                System.out.println("Por favor, ingrese un número entero válido.");
            }
        } while (ok == 0);
    }

    public static double leerDouble() {
        int ok = 0;
        do {
            try {
                Double.parseDouble(scanner.nextLine());
                ok = 1;
            } catch (NumberFormatException e) {
                System.out.println("Por favor, ingrese un número entero válido.");
            }
        } while (ok == 0);
    }

    public static void cerrar() {
        scanner.close();
    }
    
}