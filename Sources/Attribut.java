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
}
