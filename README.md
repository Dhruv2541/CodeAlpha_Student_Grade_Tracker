# Student Grade Tracker — GUI Version

A beautiful, dark-themed Java Swing desktop application that allows teachers to record student grades, calculate averages, and monitor class-wide performance metrics in real-time. Built as part of the **CodeAlpha Java Internship Program**.

---

## 📋 Table of Contents

- [Features](#-features)
- [Project Structure](#-project-structure)
- [How to Compile & Run](#-how-to-compile--run)
- [Package & Class Overview](#-package--class-overview)
- [Design Aesthetics](#-design-aesthetics)

---

## ✨ Features

- **Add Students**: Register new student names instantly.
- **Dynamic Student Selection Dropdowns**: Record grades or remove students using dynamic dropdown lists that update in real-time.
- **In-Memory Grade Management**: Track multiple decimal/double grade entries per student.
- **Live Class Statistics Dashboard**:
  - Class Average (overall average across all entries)
  - Highest Score Achieved
  - Lowest Score Achieved
  - Top Performing Student (and their average)
- **Interactive Student Table**: Displays a real-time list of students, their recorded grades, average, high, and low marks.
- **Input Validation**: Displays alerts (Pop-up dialogs) for empty/blank names, out-of-bounds grades (`0.0` to `100.0`), and duplicate names.

---

## 📁 Project Structure

```
Student_Grade_Tracker/
├── README.md
└── src/
    └── main/
        └── java/
            └── com/
                └── codealpha/
                    └── gradetracker/
                        ├── Main.java                  ← Entry point (starts Swing Thread)
                        ├── model/
                        │   └── Student.java           ← Data model
                        ├── service/
                        │   └── GradeTracker.java      ← Business logic
                        ├── ui/
                        │   └── GradeTrackerGUI.java   ← Swing dashboard UI
                        └── util/
                            └── InputValidator.java    ← Input validation helpers
```

---

## ⚙️ Prerequisites

- **Java 17** or higher
- A terminal / command prompt

---

## 🚀 How to Compile & Run

Open your terminal in the **`Student_Grade_Tracker`** directory (the folder containing this README).

### 1. Compile

Run the following command to compile all source files into an `out` folder:

```bash
javac -d out src/main/java/com/codealpha/gradetracker/Main.java src/main/java/com/codealpha/gradetracker/model/Student.java src/main/java/com/codealpha/gradetracker/service/GradeTracker.java src/main/java/com/codealpha/gradetracker/ui/GradeTrackerGUI.java src/main/java/com/codealpha/gradetracker/util/InputValidator.java
```

### 2. Run

Launch the application:

```bash
java -cp out com.codealpha.gradetracker.Main
```

---

## 📦 Package & Class Overview

| Class | Package | Purpose |
| :--- | :--- | :--- |
| `Main` | `com.codealpha.gradetracker` | Starts the GUI thread. |
| `Student` | `com.codealpha.gradetracker.model` | Represents student name, grades, and computes individual stats. |
| `GradeTracker` | `com.codealpha.gradetracker.service` | Collection service managing students and class-wide analytics. |
| `GradeTrackerGUI` | `com.codealpha.gradetracker.ui` | Main Swing container rendering a modern dashboard window. |
| `InputValidator` | `com.codealpha.gradetracker.util` | Validates grade ranges and text inputs. |

---

## 🎨 Design Aesthetics

- **Dark Theme Palette**: Features charcoal-gray and midnight-blue components with high contrast text for modern readability.
- **Card-based Stats Grid**: Styled analytics summary grid at the top of the interface.
- **Interactive JTable**: Clear borders and cell spacing showing student performance logs.

## 👤 Author

**CodeAlpha Intern**
Java Development Internship — Task: Student Grade Tracker
