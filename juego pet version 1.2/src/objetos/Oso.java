package objetos;

public class Oso extends Mascota {
    
    public Oso(String nombre) {
        String[] artes = {("  (()__(() \n " +
                    "    /       \\ \n " +
                    "   ( /    \\  \\ \n " +
                    "   \\ o o    / \n " +
                    "   (_()_)__/ \\ \n " +
                    "  / _,==.____ \\ \n " +
                    " (   |--|      ) \n " +
                    " /\\_.|__|'-.__/\\_ \n " +
                    "  / (        /     \\ \n" +
                    "  \\  \\      (      / \n" +
                    "   )  '._____)    / \n" +
                    "(((____.--(((____/ \n")
                    , 
                
                    ("")
                    ,
                    ("")
                    ,
                    ("")
                    ,
                    ("")
                    
                }
        ;
        super(nombre, 40, 45, 40, 10, artes);
    }
}
