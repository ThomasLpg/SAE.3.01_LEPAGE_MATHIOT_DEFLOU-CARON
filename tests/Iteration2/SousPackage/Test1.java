package Iteration2.SousPackage;

public class Test1 extends Test2{
    private String presentation = "Je m'appelle Henry";

    @Override
    public String direBonjour() {
        return super.direBonjour() + " " + presentation;
    }
}
