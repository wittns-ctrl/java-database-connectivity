package ac.rca.oop.inheritance;

public class Organism {
    Organism(){
        System.out.println("Organism created");
    }
}
class Animal extends Organism {
    public String sound;

    Animal(String sound) {
        super();
        this.sound = sound;
        System.out.println("Animal sound: " + sound);
    }
}
    class Canine extends Animal {
        Canine(String sound) {
            super(sound);
            System.out.println("Canine created");
        }
    }

    class Feline extends Animal {
        Feline(String sound) {
            super(sound);
            System.out.println("Feline created");
        }
    }
    class Dog extends Canine{
         Dog(){
             super("woof");
             System.out.println("Dog created");
         }
    }

    class Wolf extends Canine{
       Wolf(){
           super ("Howl");

           System.out.println("Wolf created");
       }
    }

    class Lion extends Feline{
       Lion(){
           super("Roar");
           System.out.println("Lion created");
       }
    }

    class Cat extends Feline{
    Cat(){
        super("Meow");
        System.out.println("Cat created");
        }
    }

