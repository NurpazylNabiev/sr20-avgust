package env;

public class Suv extends Car {
    @Override
    public void gas(){
        System.out.println(getModel() + " gas berdi");
    }
    @Override
    public void brake(){
        System.out.println(getModel() + " tormoz basty");
    }
}
