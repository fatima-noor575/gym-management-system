import java.util.ArrayList;

/**
 * Gym class - manages members and trainers
 * Uses ArrayList to store data (no database)
 */
public class Gym {
    private String gymName;
    private ArrayList<Member> members;
    private ArrayList<Trainer> trainers;

    public Gym(String gymName) {
        this.gymName = gymName;
        this.members = new ArrayList<>();
        this.trainers = new ArrayList<>();

        // Add sample trainers for demo
        trainers.add(new Trainer("T001", "John Smith", 30, "Weightlifting"));
        trainers.add(new Trainer("T002", "Sarah Jones", 28, "Yoga"));
        trainers.add(new Trainer("T003", "Mike Brown", 35, "Cardio"));
    }

    // Add a new member
    public void addMember(Member member) {
        members.add(member);
    }

    // Remove a member by ID
    public boolean removeMember(String memberId) {
        for (int i = 0; i < members.size(); i++) {
            if (members.get(i).getId().equals(memberId)) {
                members.remove(i);
                return true;
            }
        }
        return false;
    }

    // Assign trainer to member
    public boolean assignTrainerToMember(String memberId, String trainerId) {
        Member member = findMemberById(memberId);
        Trainer trainer = findTrainerById(trainerId);

        if (member != null && trainer != null) {
            member.setAssignedTrainer(trainer);
            return true;
        }
        return false;
    }

    // Find member by ID
    public Member findMemberById(String id) {
        for (Member m : members) {
            if (m.getId().equals(id)) {
                return m;
            }
        }
        return null;
    }

    // Find trainer by ID
    public Trainer findTrainerById(String id) {
        for (Trainer t : trainers) {
            if (t.getId().equals(id)) {
                return t;
            }
        }
        return null;
    }

    // Show all members
    public String showAllMembers() {
        if (members.isEmpty()) {
            return "No members registered yet.";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("===== ALL MEMBERS =====\n");
        for (Member m : members) {
            sb.append(m.displayInfo()).append("\n");
        }
        sb.append("Total Members: ").append(members.size());
        return sb.toString();
    }

    // Show all trainers
    public String showAllTrainers() {
        StringBuilder sb = new StringBuilder();
        sb.append("===== AVAILABLE TRAINERS =====\n");
        for (Trainer t : trainers) {
            sb.append(t.displayInfo()).append("\n");
        }
        return sb.toString();
    }

    // Getters
    public ArrayList<Member> getMembers() { return members; }
    public ArrayList<Trainer> getTrainers() { return trainers; }
    public String getGymName() { return gymName; }
}
