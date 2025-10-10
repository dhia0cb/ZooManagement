package org.example.main1;



import model.Animal;
import model.Zoo;

public class ZooManagement {
    public static void main(String[] args) {

        Zoo myZoo = new Zoo("My model.Zoo", "Tunis", 5); // smaller for testing full zoo

        // Create animals
        Animal lion = new Animal("Feline", "Lion", 8, true);
        Animal tiger = new Animal("Feline", "Tiger", 5, true);
        Animal bear = new Animal("Ursidae", "Bear", 6, true);
        Animal wolf = new Animal("Canidae", "Wolf", 4, true);
        Animal fox = new Animal("Canidae", "Fox", 3, true);
        Animal duplicateLion = new Animal("Feline", "Lion", 8, true); // duplicate for testing

        // Test addAnimal (Instruction 10 & 12)
        myZoo.addAnimal(lion);
        myZoo.addAnimal(tiger);
        myZoo.addAnimal(bear);
        myZoo.addAnimal(wolf);
        myZoo.addAnimal(fox);

        // Try to add one more beyond capacity
        boolean added = myZoo.addAnimal(duplicateLion);
        System.out.println("Trying to add duplicate lion: " + added); // should print false

        // Display all animals (Instruction 11)
        myZoo.displayAnimals();

        // Search animals
        int index = myZoo.searchAnimal(lion);
        System.out.println("Lion found at index: " + index);

        index = myZoo.searchAnimal(duplicateLion);
        System.out.println("Duplicate Lion search index: " + index);

        // Remove an animal (Instruction 13)
        boolean removed = myZoo.removeAnimal(tiger);
        System.out.println("Tiger removed: " + removed);

        myZoo.displayAnimals();

        // Check if zoo is full (Instruction 15)
        System.out.println("Is zoo full? " + myZoo.isZooFull());

        // Compare two zoos (Instruction 16)
        Zoo zoo2 = new Zoo("model.Zoo 2", "Sfax", 5);
        zoo2.addAnimal(new Animal("Elephantidae", "Elephant", 10, true));
        zoo2.addAnimal(new Animal("Feline", "Cheetah", 6, true));

        Zoo biggerZoo =
                Zoo.comparerZoo(myZoo, zoo2);
        System.out.println("model.Zoo with more animals: " + biggerZoo.getName());
    }
}
