package Iteration2.SousPackage;

import Iteration2.Test3;
import Iteration2.Test4;

public class Test2 implements Test3 {
    private Test4 t;
    private String string = "Bonjour";

    @Override
    public String direBonjour() {
        return string;
    }
}
