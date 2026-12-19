

import java.util.Scanner;

public class LectorConsola {
    private static Scanner scanner = new Scanner(System.in);

    public static String leerString() {
        return scanner.nextLine();
    }

    public static int leerEntero() {
        boolean ok = false;
        int resultado = 0;
        do {
            try {
                resultado = Integer.parseInt(scanner.nextLine());
                ok = true;
            } catch (NumberFormatException e) {
                System.out.println("Por favor, ingrese un número entero válido.");
            }
        } while (!ok);
        return resultado;
    }

    public static double leerDouble() {
        boolean ok = false;
        double resultado = 0;
        do {
            try {
                resultado = Double.parseDouble(scanner.nextLine());
                ok = true;
            } catch (NumberFormatException e) {
                System.out.println("Por favor, ingrese un número entero válido.");
            }
        } while (!ok);
        return resultado;
    }

    public static void cerrarScanner() {
        scanner.close();
    }
}