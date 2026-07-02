/**
 * Member class - inherits from Person (Inheritance)
 * Represents a gym member
 */
public class Member extends Person {
    private String membershipType;
    private String phone;
    private Trainer assignedTrainer;

    public Member(String id, String name, int age, String membershipType, String phone) {
        super(id, name, age);
        this.membershipType = membershipType;
        this.phone = phone;
        this.assignedTrainer = null;
    }

    // Getters and Setters
    public String getMembershipType() { return membershipType; }
    public void setMembershipType(String membershipType) { this.membershipType = membershipType; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public Trainer getAssignedTrainer() { return assignedTrainer; }
    public void setAssignedTrainer(Trainer trainer) { this.assignedTrainer = trainer; }

    // Method to register member (business logic)
    public void registerMember() {
        System.out.println("Member registered: " + getName());
    }

    // Polymorphism: overriding displayInfo() from Person
    @Override
    public String displayInfo() {
        String trainerInfo = (assignedTrainer != null) ? assignedTrainer.getName() : "Not assigned";
        return "ID: " + getId() + " | Name: " + getName() + " | Age: " + getAge() +
               " | Membership: " + membershipType + " | Phone: " + phone +
               " | Trainer: " + trainerInfo;
    }

    // Used by JComboBox to show readable label
    @Override
    public String toString() {
        return getId() + " - " + getName();
    }
}
