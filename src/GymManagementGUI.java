import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * GymManagementGUI - Main GUI class using Java Swing
 * Provides a simple interface to manage gym members and trainers
 */
public class GymManagementGUI extends JFrame implements ActionListener {

    // Gym instance to manage data
    private Gym gym;

    // GUI Components - Add Member
    private JTextField txtMemberId, txtName, txtAge, txtPhone;
    private JComboBox<String> comboMembership;

    // GUI Components - Assign Trainer (dropdowns, no typing IDs)
    private JComboBox<Member> comboMember;
    private JComboBox<Trainer> comboTrainer;

    // Output + buttons
    private JTextArea txtOutput;
    private JButton btnAddMember, btnShowMembers, btnShowTrainers,
                    btnAssignTrainer, btnRefresh, btnClear;

    public GymManagementGUI() {
        gym = new Gym("FitLife Gym");

        setTitle("Gym Management System");
        setSize(750, 680);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // ===== TITLE =====
        JLabel lblTitle = new JLabel("FitLife Gym - Management System", JLabel.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitle.setForeground(new Color(0, 102, 204));
        mainPanel.add(lblTitle, BorderLayout.NORTH);

        // ===== CENTER =====
        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));

        // --- Add Member Form ---
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 8));
        formPanel.setBorder(BorderFactory.createTitledBorder("Add New Member"));

        formPanel.add(new JLabel("Member ID:"));
        txtMemberId = new JTextField();
        formPanel.add(txtMemberId);

        formPanel.add(new JLabel("Name:"));
        txtName = new JTextField();
        formPanel.add(txtName);

        formPanel.add(new JLabel("Age:"));
        txtAge = new JTextField();
        formPanel.add(txtAge);

        formPanel.add(new JLabel("Phone:"));
        txtPhone = new JTextField();
        formPanel.add(txtPhone);

        formPanel.add(new JLabel("Membership Type:"));
        String[] plans = {"Basic ($30/month)", "Premium ($50/month)", "VIP ($80/month)"};
        comboMembership = new JComboBox<>(plans);
        formPanel.add(comboMembership);

        centerPanel.add(formPanel, BorderLayout.NORTH);

        // --- Assign Trainer Panel (dropdowns) ---
        JPanel assignPanel = new JPanel(new GridLayout(2, 2, 10, 8));
        assignPanel.setBorder(BorderFactory.createTitledBorder("Assign Trainer to Member"));

        assignPanel.add(new JLabel("Select Member:"));
        comboMember = new JComboBox<>();
        assignPanel.add(comboMember);

        assignPanel.add(new JLabel("Select Trainer:"));
        comboTrainer = new JComboBox<>();
        for (Trainer t : gym.getTrainers()) {
            comboTrainer.addItem(t);
        }
        assignPanel.add(comboTrainer);

        centerPanel.add(assignPanel, BorderLayout.CENTER);

        // --- Output ---
        txtOutput = new JTextArea(12, 50);
        txtOutput.setEditable(false);
        txtOutput.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(txtOutput);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Output / Information"));
        centerPanel.add(scrollPane, BorderLayout.SOUTH);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // ===== BUTTONS =====
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        btnAddMember     = styledButton("Add Member",       new Color(0, 153, 76));
        btnShowMembers   = styledButton("Show Members",     new Color(0, 102, 204));
        btnShowTrainers  = styledButton("Show Trainers",    new Color(102, 51, 153));
        btnAssignTrainer = styledButton("Assign Trainer",   new Color(255, 153, 0));
        btnRefresh       = styledButton("Refresh List",     new Color(70, 130, 180));
        btnClear         = styledButton("Clear Output",     new Color(153, 153, 153));

        buttonPanel.add(btnAddMember);
        buttonPanel.add(btnShowMembers);
        buttonPanel.add(btnShowTrainers);
        buttonPanel.add(btnAssignTrainer);
        buttonPanel.add(btnRefresh);
        buttonPanel.add(btnClear);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
        refreshMemberCombo();
        setVisible(true);
    }

    private JButton styledButton(String text, Color bg) {
        JButton b = new JButton(text);
        b.setBackground(bg);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.addActionListener(this);
        return b;
    }

    // Refresh dropdown of members after add
    private void refreshMemberCombo() {
        comboMember.removeAllItems();
        for (Member m : gym.getMembers()) {
            comboMember.addItem(m);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();
        if (src == btnAddMember)         addMemberAction();
        else if (src == btnShowMembers)  txtOutput.setText(gym.showAllMembers());
        else if (src == btnShowTrainers) txtOutput.setText(gym.showAllTrainers());
        else if (src == btnAssignTrainer)assignTrainerAction();
        else if (src == btnRefresh)      refreshMemberCombo();
        else if (src == btnClear)        txtOutput.setText("");
    }

    private void addMemberAction() {
        String id = txtMemberId.getText().trim();
        String name = txtName.getText().trim();
        String ageStr = txtAge.getText().trim();
        String phone = txtPhone.getText().trim();
        String membership = comboMembership.getSelectedItem().toString();

        if (id.isEmpty() || name.isEmpty() || ageStr.isEmpty() || phone.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            int age = Integer.parseInt(ageStr);
            if (age <= 0 || age > 120) {
                JOptionPane.showMessageDialog(this, "Please enter a valid age!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (gym.findMemberById(id) != null) {
                JOptionPane.showMessageDialog(this, "Member ID already exists!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Member member = new Member(id, name, age, membership, phone);
            member.registerMember();
            gym.addMember(member);
            refreshMemberCombo();
            comboMember.setSelectedItem(member);

            txtOutput.setText("Member added successfully!\n\n" + member.displayInfo());
            txtMemberId.setText(""); txtName.setText(""); txtAge.setText(""); txtPhone.setText("");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Age must be a number!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // ===== ASSIGN TRAINER (proper version) =====
    private void assignTrainerAction() {
        // 1. Make sure there is at least one member
        if (gym.getMembers().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "No members registered yet.\nPlease add a member first.",
                "No Members", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 2. Get selected member & trainer from dropdowns
        Member member  = (Member)  comboMember.getSelectedItem();
        Trainer trainer = (Trainer) comboTrainer.getSelectedItem();

        if (member == null || trainer == null) {
            JOptionPane.showMessageDialog(this,
                "Please select both a member and a trainer.",
                "Selection Required", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // 3. Check if this trainer is already assigned to this member
        if (member.getAssignedTrainer() != null &&
            member.getAssignedTrainer().getId().equals(trainer.getId())) {
            JOptionPane.showMessageDialog(this,
                "Trainer " + trainer.getName() +
                " is already assigned to " + member.getName() + ".",
                "Already Assigned", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        // 4. Confirm reassignment if member already has a different trainer
        if (member.getAssignedTrainer() != null) {
            int choice = JOptionPane.showConfirmDialog(this,
                member.getName() + " is already assigned to " +
                member.getAssignedTrainer().getName() +
                ".\nReplace with " + trainer.getName() + "?",
                "Confirm Reassign", JOptionPane.YES_NO_OPTION);
            if (choice != JOptionPane.YES_OPTION) return;
        }

        // 5. Perform assignment via Gym (business logic stays in model)
        boolean ok = gym.assignTrainerToMember(member.getId(), trainer.getId());
        if (ok) {
            trainer.assignTrainer(); // log to console
            txtOutput.setText(
                "✔ Trainer assigned successfully!\n\n" +
                "Member : " + member.getName()  + " (" + member.getId()  + ")\n" +
                "Trainer: " + trainer.getName() + " (" + trainer.getId() + ")\n" +
                "Specialization: " + trainer.getSpecialization() + "\n\n" +
                "--- Updated Member Info ---\n" + member.displayInfo()
            );
        } else {
            JOptionPane.showMessageDialog(this,
                "Assignment failed. Member or Trainer not found.",
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(GymManagementGUI::new);
    }
}
