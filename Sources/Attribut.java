import java.lang.reflect.*;

public class Attribut {
    private String nom;
    private String type;
    private String annotation;

    public Attribut(Field f){
        this.nom = f.getName();
        this.type = f.getType().getSimpleName();
        this.annotation = Modifier.toString(f.getModifiers());
    }

    public String getNom() {
        return nom;
    }

    public String getType() {
        return type;
    }

    public String getAnnotation() {
        return annotation;
    }
}
