public class Zoo {
    private static final int MAX_CAGES = 25; // Instruction 14: constant
    private Animal[] animals;
    private String name;
    private String city;
    private int nbrCages;
    private int animalCount = 0; // counter for added animals

    // Constructor
    public Zoo(String name, String city, int nbrCages) {
        if (nbrCages > MAX_CAGES) {
            this.nbrCages = MAX_CAGES;
        } else {
            this.nbrCages = nbrCages;
        }
        animals = new Animal[this.nbrCages];
        this.name = name;
        this.city = city;
    }

    // Display zoo info
    public void displayZoo() {
        System.out.println("Zoo name: " + name);
        System.out.println("City: " + city);
        System.out.println("Number of cages: " + nbrCages);
    }

    // Add an animal (Instruction 10 & 12)
    public boolean addAnimal(Animal animal) {
        if (isZooFull()) {
            System.out.println("Zoo is full! Cannot add " + animal.getName());
            return false;
        }
        if (searchAnimal(animal) != -1) {
            System.out.println("Animal already exists: " + animal.getName());
            return false;
        }
        animals[animalCount] = animal;
        animalCount++;
        return true;
    }

    // Display all animals (Instruction 11)
    public void displayAnimals() {
        if (animalCount == 0) {
            System.out.println("No animals in the zoo.");
            return;
        }
        System.out.println("Animals in the zoo:");
        for (int i = 0; i < animalCount; i++) {
            System.out.println((i + 1) + ". " + animals[i]);
        }
    }

    // Search an animal by name (Instruction 11)
    public int searchAnimal(Animal animal) {
        for (int i = 0; i < animalCount; i++) {
            if (animals[i].getName().equals(animal.getName())) {
                return i;
            }
        }
        return -1;
    }

    // Remove an animal (Instruction 13)
    public boolean removeAnimal(Animal animal) {
        int index = searchAnimal(animal);
        if (index == -1) return false;

        for (int i = index; i < animalCount - 1; i++) {
            animals[i] = animals[i + 1];
        }
        animals[animalCount - 1] = null;
        animalCount--;
        return true;
    }

    // Check if zoo is full (Instruction 15)
    public boolean isZooFull() {
        return animalCount >= nbrCages;
    }

    // Compare two zoos (Instruction 16)
    public static Zoo comparerZoo(Zoo z1, Zoo z2) {
        return z1.animalCount >= z2.animalCount ? z1 : z2;
    }

    // Getters
    public int getAnimalCount() {
        return animalCount;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Zoo{name='" + name + "', city='" + city + "', nbrCages=" + nbrCages + ", animalCount=" + animalCount + "}";
    }
}
