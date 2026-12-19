import objetos.Mascota;
import objetos.Oso;
import objetos.Perro;
import objetos.Tortuga;

public class App {

    private static Mascota miMascota;

    public static void main(String[] args) throws Exception {

        int opcion;
        do {
            mostrarMenu(1);
            opcion = LectorConsola.leerEntero();
            ejecutarOpcion(opcion);
        } while (opcion != 3);

    }

    private static void mostrarMenu(int nivel) {
        switch (nivel) {
            // MENU PRINCIPAL
            case 1:
                System.out.println("\n+                     _                              _   +");
                System.out.println("+                    | |                            | |  +");
                System.out.println("+ _ __ __ _ _ __   __| | ___  _ __ ___    _ __   ___| |_ +");
                System.out.println("+| '__/ _` | '_   / _` |/ _  | '_ ` _    | '_   / _  __ |+");
                System.out.println("+| | | (_| | | | | (_| | (_) | | | | | | | |_) |  __/ |_ +");
                System.out.println("+|_|   __,_|_| |_|_ _,_| ___/|_| |_| |_| | .__/  ___| __|+");
                System.out.println("+                                        | |             +");
                System.out.println("+                                        |_|             +");
                System.out.println("**********************************************************");

                // en la siguiente version añadir un apartado de guardar partida
                System.out.println(ColoresANSI.YELLOW + "+                   1)nueva partida                      +");
                System.out.println(ColoresANSI.ORANGE + "+                   2)Como jugar                          +");
                System.out.println(ColoresANSI.RED + "+                   3)salir                              +");
                System.out.println(ColoresANSI.RESET);

                break;

            // MENU DE CREACION DE MASCOTA
            case 2:
                System.out.println("¿Qué mascota quieres?");
                System.out.println("1)Perro");
                System.out.println("2)Oso");
                System.out.println("3)Tortuga");
                break;
            // MENU DE PARTIDA
            case 3:
                System.out.println("¿Qué quieres hacer con " + miMascota.getNombre() + "?");
                System.out.println(ColoresANSI.YELLOW + "1)Jugar");
                System.out.println(ColoresANSI.ORANGE + "2)Alimentar");
                System.out.println(ColoresANSI.BLUE + "3)Enseñar");
                System.out.println(ColoresANSI.GREEN + "4)Descansar");
                System.out.println(ColoresANSI.PURPLE + "5)Estadísticas");
                System.out.println(ColoresANSI.RED + "6)Salir");
                System.out.println(ColoresANSI.RESET);
                break;
            default:
                break;
        }

    }

    private static void ejecutarOpcion(int opcion) {
        switch (opcion) {
            // NUEVA PARTIDA
            case 1:
                partidaNueva();
                break;
            // COMO JUGAR
            case 2:
                comoJugar();
                break;
            // SALIR
            case 3:
                salir();
                break;
            default:
                System.out.println(ColoresANSI.RED + "Opción no válida.");
                System.out.println(ColoresANSI.RESET);
                break;
        }

    }

    private static void ejecutarOpcionPartida(int opcion) {
        switch (opcion) {
            // JUGAR
            case 1:
                jugar();
                break;
            // ALIMENTAR
            case 2:
                alimentar();
                break;
            // ENSENAR
            case 3:
                ensenyar();
                break;
            // DESCANSAR
            case 4:
                descansar();
                break;
            // ESTADISTICAS
            case 5:
                estadisticas();
                break;
            // SALIR
            case 6:
                break;
            default:
                break;
        }

    }

    private static void salir() {
        System.out.println("saliendo del programa...");
        LectorConsola.cerrarScanner();

    }

    private static void estadisticas() {
        System.out.println("Estadísticas de " + miMascota.getNombre() + ":");
        System.out.println(ColoresANSI.YELLOW + "Felicidad: " + miMascota.getFelicidad());
        System.out.println(ColoresANSI.GREEN + "Hambre: " + miMascota.getHambre());
        System.out.println(ColoresANSI.BLUE + "Inteligencia: " + miMascota.getInteligencia());
        System.out.println(ColoresANSI.ORANGE + "Energía: " + miMascota.getEnergia());
        System.out.println(ColoresANSI.RESET);
    }

    private static void descansar() {
        System.out.println(miMascota.getArte(4));
        System.out.println(miMascota.getNombre() + " se está echando una siesta para recuperar energía.");
        miMascota.setEnergia(miMascota.getEnergia() + 20);
    }

    private static void ensenyar() {
        System.out.println(miMascota.getArte(3));
        double num1;
        double num2;
        double resultado;
        int operacion;
        System.out.println("por alguna extraña razon " + miMascota.getNombre() + " ahora sabe sumar y restar : ");
        miMascota.setInteligencia(miMascota.getInteligencia() + 20);
        miMascota.setEnergia(miMascota.getEnergia() - 9);
        System.out.println("1) Sumar  2) Restar");
        operacion = LectorConsola.leerEntero();
        System.out.println("Introduce el primer número:");
        num1 = LectorConsola.leerDouble();
        System.out.println("Introduce el segundo número:");
        num2 = LectorConsola.leerDouble();
        switch (operacion) {

            case 1:
                resultado = num1 + num2;
                System.out.println("El resultado de la suma es: " + resultado);
                break;

            case 2:
                resultado = num1 - num2;
                System.out.println("El resultado de la resta es: " + resultado);
                break;

            default:
                System.out.println("Opcion no valida");
        }

    }

    private static void alimentar() {
        System.out.println(miMascota.getArte(2));
        System.out.println(miMascota.getNombre() + " ha comido mucho ");
        miMascota.setHambre(miMascota.getHambre() - 10);
        miMascota.setEnergia(miMascota.getEnergia() - 10);
    }

    private static void jugar() {

        System.out.println(miMascota.getArte(1));
        System.out.println(miMascota.getNombre() + " Se lo esta pasando muy bien c: ");
        miMascota.setFelicidad(miMascota.getFelicidad() + 10);
        miMascota.setEnergia(miMascota.getEnergia() - 10);
    }

    private static void partidaNueva() {
        crearMascota();
        int opcion;
        do {
            mostrarMenu(3);
            do {
                opcion = LectorConsola.leerEntero();
                if (opcion < 1 || opcion > 6) {
                    System.out.println(ColoresANSI.RED + "Opción no válida.");
                    System.out.println(ColoresANSI.RESET);
                }
            } while (opcion < 1 || opcion > 6);

            ejecutarOpcionPartida(opcion);
            miMascota.corregirEstadisticas();

        } while (opcion != 6 && miMascota.getEnergia() > 0);

    }

    private static void comoJugar() {

        System.out.println("Bienvenido a randompet,\n " +
                "En este juego tendras que cuidar a una mascota \n" +
                "Para que esté lo mas feliz posible \n" +
                "Para ello tendrás una serie de opciones que \n" +
                "Dependiendo de cual eligas este sumará o restará puntos \n" +
                "Diviertete c: \n");
    }

    private static void crearMascota() {
        String nombre;
        Boolean aceptado = false;
        do {
            System.out.println("Dime el nombre de tu mascota: ");
            nombre = LectorConsola.leerString();
            System.out.println("Tu mascota se llama " + nombre + ". ¿Es correcto? (s/n)");
            String respuesta = LectorConsola.leerString();
            if (respuesta.equalsIgnoreCase("s")) {
                aceptado = true;
            }
        } while (!aceptado);
        int opcion;
        do {
            mostrarMenu(2);
            opcion = LectorConsola.leerEntero();
        } while (opcion < 1 || opcion > 3);
        crearMascotaTipo(opcion, nombre);

    }

    private static void crearMascotaTipo(int tipo, String nombre) {
        switch (tipo) {
            case 1:
                // Crear perro
                miMascota = new Perro(nombre);
                break;
            case 2:
                // Crear oso
                miMascota = new Oso(nombre);
                break;
            case 3:
                // Crear tortuga
                miMascota = new Tortuga(nombre);
                break;
        }
        System.out.println(miMascota.getArte(0));
    }

}