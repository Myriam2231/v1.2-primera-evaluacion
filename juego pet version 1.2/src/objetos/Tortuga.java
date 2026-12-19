package objetos;

public class Tortuga extends Mascota {
    
    public Tortuga(String nombre) {
        //TODO: METER ARTE DE TORTUGA
        String[] artes =  {"              __"+
                         "   .,-;-;-,. /'_\\"+
                         " _/_/_/_|_\\_\\) /\\ "+
                         " '-<_><_><_>=/\\ "+
                         "  `/_/====/_/-'\\_\\  "};
        super(nombre, 10, 30, 0, 20, arte);
    }
    
}
