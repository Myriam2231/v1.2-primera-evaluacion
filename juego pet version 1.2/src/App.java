import objetos.Mascota;
import objetos.Oso;
import objetos.Perro;
import objetos.Tortuga;
import util.LectorConsola;

public class App {

    private static Mascota miMascota;

    public static void main(String[] args) throws Exception {

        int opcion;
        do {
            mostrarMenu( 1);
            opcion = LectorConsola.leerEntero();
            ejecutarOpcion(opcion);
        } while (opcion != 3);
        LectorConsola.cerrar();
        
    }

    private static void mostrarMenu(int nivel) {
            switch (nivel) {
                //MENU PRINCIPAL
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

        //en la siguiente version añadir un apartado de guardar partida 
                    System.out.println("+                   1)nueva partida                      +");
                    System.out.println("+                   2)Como jugar                          +");
                    System.out.println("+                   3)salir                              +");

                    break;
            
                //MENU DE CREACION DE MASCOTA
                case 2:
                    System.out.println("¿Qué mascota quieres?");
                    System.out.println("1)Perro");
                    System.out.println("2)Oso");
                    System.out.println("3)Tortuga");
                    break;
                //MENU DE PARTIDA
                case 3:
                    System.out.println("¿Qué quieres hacer con " + miMascota.getNombre() + "?");
                    System.out.println("1)Jugar");
                    System.out.println("2)Alimentar");
                    System.out.println("3)Enseñar");
                    System.out.println("4)Descansar");
                    System.out.println("5)Estadísticas");
                    System.out.println("6)Salir");
                    break;
                default:
                    break;
            }


    }

    private static void ejecutarOpcion(int opcion) {
        switch (opcion) {
            //NUEVA PARTIDA
            case 1:
                partidaNueva();
                break;
            //COMO JUGAR
            case 2:
                comoJugar();
                break;
            //SALIR
            case 3:
                System.out.println("Saliendo del programa...");
                break;
            default:
                System.out.println("Opción no válida.");
                break;
        }

    }

    private static void ejecutarOpcionPartida(int opcion) {
        switch (opcion) {
            //JUGAR
            case 1:
                jugar();
                break;
            //ALIMENTAR
            case 2:
                alimentar();
                break;
            //ENSENAR
            case 3:
                enseñar();
                break;
            //DESCANSAR
            case 4:
                descansar();
                break;
            //ESTADISTICAS
            case 5:
                estadisticas();
                break;
            //SALIR
            case 6:
                salir();
                break;
            default:
                System.out.println("Opción no válida.");
                break;
        }

    }   

    private static void salir() {
        System.out.println("saliendo del programa...");
        
    }

    private static void estadisticas() {
        // TODO Auto-generated method stub
       
     
    }

    private static void descansar() {
        
        System.out.println(miMascota.getNombre() + " se está echando una siesta para recuperar energía.");
        miMascota.setEnergia(miMascota.getEnergia() + 20);
    }

    private static void enseñar() {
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
            opcion = LectorConsola.leerEntero();
            ejecutarOpcionPartida(opcion);
            //TODO: BALANCEO DE STATS

        } while (opcion != 6 && miMascota.getEnergia() > 0);

    }

    private static void comoJugar(){

      System.out.println("Bienvenido a randompet, "+
        "En este juego tendras que cuidar a una mascota "+
        "Para que esté lo mas feliz posible"+
        "Para ello tendrás una serie de opciones que "+
        "Dependiendo de cual eligas este sumará o restará puntos "+
        "Diviertete c:");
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
            opcion = LectorConsola.leerEntero();
            mostrarMenu(2);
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
    }

}