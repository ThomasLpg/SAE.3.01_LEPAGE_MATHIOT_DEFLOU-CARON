import java.lang.reflect.*;
import java.util.ArrayList;

public class Methode{
    private String nom;
    private String annotation;
    private ArrayList<String> parametres = new ArrayList<>();
    private String typeRetour;

    public Methode(Method m){
        this.nom = m.getName();
        this.annotation = Modifier.toString(m.getModifiers());
        Class<?> [] para = m.getParameterTypes();
        for(Class<?> cl : para){
            this.parametres.add(cl.getSimpleName());
        }
        this.typeRetour = m.getReturnType().getSimpleName();
    }

    public String getNom() {
        return nom;
    }

    public String getAnnotation() {
        return annotation;
    }

    public ArrayList<String> getParametres() {
        return parametres;
    }

    public String getTypeRetour() {
        return typeRetour;
    }
}
