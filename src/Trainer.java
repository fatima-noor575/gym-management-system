/**
 * Trainer class - inherits from Person (Inheritance)
 * Represents a gym trainer
 */
public class Trainer extends Person {
    private String specialization;

    public Trainer(String id, String name, int age, String specialization) {
        super(id, name, age);
        this.specialization = specialization;
    }

    // Getters and Setters
    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }

    // Method to assign trainer
    public void assignTrainer() {
        System.out.println("Trainer " + getName() + " assigned.");
    }

    // Polymorphism: overriding displayInfo() from Person
    @Override
    public String displayInfo() {
        return "ID: " + getId() + " | Name: " + getName() + " | Age: " + getAge() +
               " | Specialization: " + specialization;
    }

    // Used by JComboBox to show readable label
    @Override
    public String toString() {
        return getId() + " - " + getName() + " (" + specialization + ")";
    }
}
