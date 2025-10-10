package model;

public class Animal {
    private String family;
    private String name;
    private int age;
    private boolean isMammal;

    public Animal(String family, String name, int age, boolean isMammal) {
        this.family = family;
        this.name = name;
        setAge(age); // validate age
        this.isMammal = isMammal;
    }

    public void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative");
        }
        this.age = age;
    }

    public int getAge() { return age; }
    public String getName() { return name; }
    public String getFamily() { return family; }
    public boolean isMammal() { return isMammal; }

    public void displayAnimal() {
        System.out.println("model.Animal name: " + name);
        System.out.println("Family: " + family);
        System.out.println("Age: " + age);
        System.out.println("Is mammal: " + isMammal);
    }

    @Override
    public String toString() {
        return "model.Animal{name='" + name + "', family='" + family + "', age=" + age + ", isMammal=" + isMammal + "}";
    }
}
