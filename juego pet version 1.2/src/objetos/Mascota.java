package objetos;

public class Mascota {
    private String nombre;
    private int felicidad;
    private int hambre;
    private int inteligencia;
    private int energia;

    private Mascota(String nombre, int inteligencia, int energia, int hambre, int felicidad) {
        this.nombre = nombre;
        this.inteligencia = inteligencia;
        this.energia = energia;
        this.hambre = hambre;
        this.felicidad = felicidad;
    }
}
