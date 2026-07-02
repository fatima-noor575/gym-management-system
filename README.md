# Gym Management System

A simple Java Swing application demonstrating core Object-Oriented Programming (OOP) concepts for managing gym members and trainers.

---

## 1. Project Report

### Project Name
Gym Management System

### Programming Language
Java (JDK 8 or higher)

### GUI Framework
Java Swing (AWT)

### Objective
To build a simple, working gym management application that uses core OOP principles in a practical, real-world scenario.

### OOP Concepts Used

| Concept | Where Used | Explanation |
|---------|-----------|-------------|
| **Encapsulation** | All classes (Person, Member, Trainer, Membership) | Private fields with public getters/setters to protect data |
| **Inheritance** | Member and Trainer classes | Both extend the abstract `Person` class, reusing id, name, age fields |
| **Polymorphism** | `displayInfo()` method | Each subclass overrides `displayInfo()` to show its own details |
| **Abstraction** | `Person` abstract class | Cannot create a raw Person; only specific types (Member/Trainer) can be instantiated |

### Classes Implemented

1. **Person.java** - Abstract base class with id, name, age and abstract `displayInfo()`
2. **Member.java** - Inherits Person, adds membershipType, phone, trainer assignment
3. **Trainer.java** - Inherits Person, adds specialization
4. **Membership.java** - Represents a membership plan (name, duration, fee)
5. **Gym.java** - Main manager class using ArrayList to store members/trainers
6. **GymManagementGUI.java** - Swing GUI with forms, buttons, and output area

---

## 2. How to Run

### Compile:
```bash
cd GymManagementSystem/src
javac *.java
```

### Run:
```bash
java GymManagementGUI
```

---

## 3. System Flow

1. User launches the application
2. Main window opens with:
   - Input form (ID, Name, Age, Phone, Membership Type)
   - Trainer assignment section (Member ID, Trainer ID)
   - Action buttons (Add Member, Show All, Assign Trainer, Clear)
   - Output text area for results
3. User fills form and clicks "Add Member" to register
4. User can view all members and trainers with "Show All Members"
5. User can assign a trainer to a member using IDs

---

## 4. Sample Interaction

### Example 1: Adding a Member
```
Member ID: M001
Name: Ali Khan
Age: 25
Phone: 03001234567
Membership Type: Premium ($50/month)
[Click: Add Member]

Output:
Member added successfully!
ID: M001 | Name: Ali Khan | Age: 25 | Membership: Premium ($50/month) | Phone: 03001234567 | Trainer: Not assigned
```

### Example 2: Showing All Members
```
[Click: Show All Members]

Output:
===== ALL MEMBERS =====
ID: M001 | Name: Ali Khan | Age: 25 | Membership: Premium ($50/month) | Phone: 03001234567 | Trainer: Not assigned
Total Members: 1

===== AVAILABLE TRAINERS =====
ID: T001 | Name: John Smith | Age: 30 | Specialization: Weightlifting
ID: T002 | Name: Sarah Jones | Age: 28 | Specialization: Yoga
ID: T003 | Name: Mike Brown | Age: 35 | Specialization: Cardio
```

### Example 3: Assigning a Trainer
```
Member ID: M001
Trainer ID: T002
[Click: Assign Trainer]

Output:
Trainer assigned successfully!
ID: M001 | Name: Ali Khan | Age: 25 | Membership: Premium ($50/month) | Phone: 03001234567 | Trainer: Sarah Jones
```

---

## 5. Viva Preparation Questions & Answers

### Q1. What is OOP?
**A:** Object-Oriented Programming is a programming style where we organize code into objects that contain both data (attributes) and methods (functions). It helps make code reusable and easier to maintain.

### Q2. What are the 4 main OOP concepts?
**A:**
1. **Encapsulation** - Hiding data using private variables and providing getters/setters
2. **Inheritance** - A child class gets properties from a parent class
3. **Polymorphism** - Same method name behaves differently in different classes
4. **Abstraction** - Hiding complex details, showing only essential features

### Q3. How did you use Encapsulation?
**A:** In all model classes (Person, Member, Trainer, Membership), I made the fields `private` and provided public `getter` and `setter` methods. This protects the data from direct outside modification.

### Q4. How did you use Inheritance?
**A:** Both `Member` and `Trainer` classes extend the `Person` class. They automatically get the `id`, `name`, and `age` fields without rewriting them.

### Q5. How did you use Polymorphism?
**A:** The `displayInfo()` method is declared as abstract in `Person`. Both `Member` and `Trainer` override it to show their own specific details. When called on a Member object, it shows membership info; on a Trainer, it shows specialization.

### Q6. How did you use Abstraction?
**A:** `Person` is an abstract class. We cannot create a `new Person()` directly. We must create either a `Member` or `Trainer`. This enforces that every person in our system is a specific type.

### Q7. Why did you use ArrayList?
**A:** ArrayList is a dynamic collection that can grow and shrink automatically. It makes it easy to add, remove, and iterate over members and trainers without worrying about array size.

### Q8. What is the difference between an abstract class and a normal class?
**A:** An abstract class cannot be instantiated (you cannot use `new` on it). It may contain abstract methods that must be implemented by subclasses. A normal class can be instantiated directly.

### Q9. What does `@Override` mean?
**A:** It tells the compiler that this method is overriding a method from the parent class. It helps catch errors if the method signature doesn't match.

### Q10. Why did you use Java Swing?
**A:** Swing is a built-in Java GUI toolkit. It provides ready-made components like JFrame, JButton, JTextField, and JTable, making it easy to build a desktop application without external libraries.

### Q11. What is the purpose of `SwingUtilities.invokeLater()`?
**A:** It ensures the GUI is created on the Event Dispatch Thread (EDT), which is the correct thread for Swing components. This prevents threading issues and makes the UI responsive.

### Q12. How does the assign trainer feature work?
**A:** The user enters a Member ID and Trainer ID. The system searches both ArrayLists. If both are found, it sets the trainer on the member object using the setter method.

### Q13. What validations did you add?
**A:** I check that fields are not empty, age is a valid positive number, and that a member ID does not already exist. This prevents invalid data from being entered.

### Q14. What would you improve if you had more time?
**A:** I would add:
- Save/load data to a file so data persists after closing
- A search/filter feature for members
- A delete member button in the GUI
- Payment tracking for memberships

### Q15. What is the role of the `Gym` class?
**A:** The `Gym` class acts as the main controller. It holds the ArrayLists of members and trainers and provides methods like `addMember()`, `removeMember()`, and `assignTrainerToMember()` to manage them.

---

## File List
- `Person.java` - Abstract base class
- `Member.java` - Member subclass
- `Trainer.java` - Trainer subclass
- `Membership.java` - Membership plan class
- `Gym.java` - Data management class
- `GymManagementGUI.java` - Swing GUI and main class
- `README.md` - This file

---

**Good luck with your OOP Lab Exam!**
