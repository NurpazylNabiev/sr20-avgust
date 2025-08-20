import env.Car;
import env.Sedan;
import env.Suv;

public class Main {
    public static void main(String[] args) {
        Sedan sedan1 = new Sedan();
        sedan1.setModel("Toyota Camry");
        sedan1.setColour("White");
        sedan1.setMaxSpeed(210);

        Sedan sedan2 = new Sedan();
        sedan2.setModel("Hyundai Elantra");
        sedan2.setColour("Blue");
        sedan2.setMaxSpeed(200);

        Suv u1 = new Suv();
        u1.setModel("Lexus LX");
        u1.setColour("Black");
        u1.setMaxSpeed(250);

        Suv u2 = new Suv();
        u2.setModel("Kia Sportage");
        u2.setColour("Red");
        u2.setMaxSpeed(220);

        Car[] cars = {sedan1, sedan2, u1, u2};
        for (Car c : cars) {
            System.out.println("Модель: " + c.getModel()
                    + ", Түсү: " + c.getColour()
                    + ", Макс. ылдамдыгы: " + c.getMaxSpeed());
            c.gas();
            c.brake();
            System.out.println();
        }

    }
}