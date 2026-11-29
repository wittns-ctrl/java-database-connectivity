package ac.rca.oop.enums;

import static ac.rca.oop.enums.Planet.EARTH;

public class Main {
    public static void main (String[] args) {

        double earthWeight = 173;
        double mass = earthWeight/EARTH.surfaceGravity();

        for (Planet P : Planet.values())
            System.out.println("your weight on %s is %f% ");

    }
}
