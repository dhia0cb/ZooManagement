package model;

public class
Zoo {
    private static final int MAX_CAGES = 25;
    private Animal[] animals;
    private String name;
    private String city;
    private int nbrCages;
    private int animalCount = 0;

    // Constructor
    public Zoo(String name, String city, int nbrCages) {
        setName(name); // validate name
        this.city = city;
        this.nbrCages = Math.min(nbrCages, MAX_CAGES);
        animals = new Animal[this.nbrCages];
    }

    // Name setter with validation
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("model.Zoo name cannot be empty");
        }
        this.name = name;
    }

    public String getName() { return name; }
    public int getNbrCages() { return nbrCages; }
    public int getAnimalCount() { return animalCount; }

    public void displayZoo() {
        System.out.println("model.Zoo name: " + name);
        System.out.println("City: " + city);
        System.out.println("Number of cages: " + nbrCages);
    }

    public boolean addAnimal(Animal animal) {
        if (isZooFull()) {
            System.out.println("model.Zoo is full! Cannot add " + animal.getName());
            return false;
        }
        if (searchAnimal(animal) != -1) {
            System.out.println("model.Animal already exists: " + animal.getName());
            return false;
        }
        animals[animalCount] = animal;
        animalCount++;
        return true;
    }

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

    public int searchAnimal(Animal animal) {
        for (int i = 0; i < animalCount; i++) {
            if (animals[i].getName().equals(animal.getName())) {
                return i;
            }
        }
        return -1;
    }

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

    public boolean isZooFull() {
        return animalCount >= nbrCages;
    }

    public static Zoo comparerZoo(Zoo z1, Zoo z2) {
        return z1.animalCount >= z2.animalCount ? z1 : z2;
    }

    @Override
    public String toString() {
        return "model.Zoo{name='" + name + "', city='" + city + "', nbrCages=" + nbrCages + ", animalCount=" + animalCount + "}";
    }
}
