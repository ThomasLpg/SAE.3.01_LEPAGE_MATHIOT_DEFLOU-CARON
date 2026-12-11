import java.lang.reflect.*;
import java.util.ArrayList;

public class Methode extends Constructeur{
    private ArrayList<String> parametres = new ArrayList<>();
    private String typeRetour;

    public Methode(Constructor<?> constructor,Method m){
        super(constructor);
        Class<?> [] para = m.getParameterTypes();
        for(Class<?> cl : para){
            this.parametres.add(cl.getSimpleName());
        }
        this.typeRetour = m.getReturnType().getSimpleName();
    }

    public String getNom() {
        return super.getNom();
    }

    public String getAnnotation() {
        return super.getAnnotation();
    }

    public ArrayList<String> getParametres() {
        return parametres;
    }

    public String getTypeRetour() {
        return typeRetour;
    }
}
