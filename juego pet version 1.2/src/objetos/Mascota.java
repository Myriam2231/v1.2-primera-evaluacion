package objetos;

public class Mascota {
    private String nombre;
    private int felicidad;
    private int hambre;
    private int inteligencia;
    private int energia;
    private String[] artes;

    protected Mascota(String nombre, int inteligencia, int energia, int hambre, int felicidad, String[] artes) {
        this.nombre = nombre;
        this.inteligencia = inteligencia;
        this.energia = energia;
        this.hambre = hambre;
        this.felicidad = felicidad;
        this.artes = artes;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getFelicidad() {
        return felicidad;
    }

    public void setFelicidad(int felicidad) {
        this.felicidad = felicidad;
    }

    public int getHambre() {
        return hambre;
    }

    public void setHambre(int hambre) {
        this.hambre = hambre;
    }

    public int getInteligencia() {
        return inteligencia;
    }

    public void setInteligencia(int inteligencia) {
        this.inteligencia = inteligencia;
    }

    public int getEnergia() {
        return energia;
    }

    public void setEnergia(int energia) {
        this.energia = energia;
    }

    public String getArte(int i) {
        return artes[i];
    }

    public void setArte(String arte, int i) {
        this.artes[i] = arte;
    }

    public void corregirEstadisticas() {
        this.felicidad = Math.max(0, Math.min(40, this.felicidad));
        this.hambre = Math.max(0, Math.min(40, this.hambre));
        this.inteligencia = Math.max(0, Math.min(40, this.inteligencia));
        this.energia = Math.max(0, Math.min(50, this.energia));
    }
    
}
