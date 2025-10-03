public class ZooManagement {
    public static void main(String[] args) {

        Animal lion = new Animal("Feline", "Lion", 8, true);

        Zoo myZoo = new Zoo("My Zoo", "Tunis", 25);

        System.out.println("=== Affichage avec displayZoo() ===");
        myZoo.displayZoo();

        System.out.println("\n=== Affichage direct avec println(myZoo) ===");
        System.out.println(myZoo);
        System.out.println(myZoo.toString());

        System.out.println("\n=== Affichage avec displayAnimal() ===");
        lion.displayAnimal();

        System.out.println("\n=== Affichage direct avec println(lion) ===");
        System.out.println(lion);
        System.out.println(lion.toString());
    }
}
