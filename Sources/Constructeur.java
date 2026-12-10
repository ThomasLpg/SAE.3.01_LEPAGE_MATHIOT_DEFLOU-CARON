import java.lang.reflect.*;
import java.util.ArrayList;

public class Constructeur {
    private String nom;
    private String annotation;
    private ArrayList<String>parametres;

    public Constructeur(Constructor<?> c){
        this.nom = c.getName();
        this.annotation = Modifier.toString(c.getModifiers());
        Class<?> [] para = c.getParameterTypes();
        for(Class<?> cl : para){
            this.parametres.add(cl.getSimpleName());
        }
    }
}
