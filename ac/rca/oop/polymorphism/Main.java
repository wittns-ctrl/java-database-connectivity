package ac.rca.oop.polymorphism;

    public class Main {
        public static void main(String[] args) {
            Animal myAnimal = new Animal();
            Animal myDog = new Dog(); // Polymorphism

            myAnimal.makeSound(); // Outputs: The animal makes a sound
            myDog.makeSound();    // Outputs: The dog barks: Woof! Woof!
        }
    }
    
