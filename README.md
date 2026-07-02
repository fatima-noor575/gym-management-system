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
