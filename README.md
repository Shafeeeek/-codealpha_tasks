# -codealpha_tasks
📚 Student Grade Tracker (Java Swing)
A modern and intuitive Java Swing application for managing student grades. Designed with a clean UI, responsive controls, and a modular code structure — perfect for learning, teaching, or customization.

✅ Features
Add Students & Grades: Easily input student names and their corresponding grades.
Grade Table Display: View all students and grades in a neatly formatted JTable.
Summary Report: Automatically generates key statistics:
Average Grade
Highest Grade
Lowest Grade
Clean & Responsive UI: Built with GridBagLayout and Swing best practices for a professional look.
Beginner-Friendly Code: Well-structured, commented, and easy to extend or modify.
Error Handling: Input validation for grades (0–100) and empty fields.
🖼️ Screenshot (Example)


1
2
3
4
5
6
7
8
9
10
11
12
13
14
15
+-------------------------------------------+
|        Student Grade Tracker              |
+------------------+------------------------+
| Name: [________] | Grade: [________]      |
|                  | [Add Student]          |
+------------------+------------------------+
|   Name           |   Grade                |
|------------------|------------------------|
| Alice Johnson    | 89                     |
| Bob Smith        | 76                     |
| Carol Davis      | 94                     |
+------------------+------------------------+
| Summary:                                 |
| Average: 86.3 | High: 94 | Low: 76       |
+------------------------------------------+
🛠️ Technologies Used
Java 8+
Swing GUI Toolkit
AWT (Abstract Window Toolkit)
JTable, JTextField, JButton, JLabel, JPanel, JFrame
🚀 How to Run
Prerequisites
Java Development Kit (JDK 8 or higher)
Any IDE (IntelliJ, Eclipse, NetBeans) or command line
Steps
Clone the repository:
bash


1
2
git clone https://github.com/yourusername/student-grade-tracker.git
cd student-grade-tracker
Compile the Java files:
bash


1
javac *.java
Run the application:
bash


1
java GradeTrackerApp
💡 Or simply open the project in your IDE and run GradeTrackerApp.java. 

📂 Project Structure


1
2
3
4
src/
├── GradeTrackerApp.java    # Main class (launches the GUI)
├── GradeTableModel.java    # Custom TableModel for JTable
└── GradeSummaryPanel.java  # Panel showing average, high, low
🧩 Key Design Principles
Separation of Concerns: UI, data model, and logic are cleanly separated.
Extensible: Easy to add features like file saving, grade categories, or subject support.
Responsive Layout: Adapts well to window resizing.
Input Validation: Prevents invalid grades (e.g., negative or >100).
🛠️ Customization Ideas
Save/load data to/from a CSV or JSON file.
Add support for multiple subjects.
Include student IDs or email fields.
Export summary report to PDF or print.
Add color-coded rows based on grade ranges.
📜 License
This project is open-source and available under the MIT License. Feel free to use, modify, and distribute for educational or personal purposes.

🙌 Feedback & Contributions
Have a suggestion or found a bug? Open an issue or submit a pull request! Contributions are welcome.

🎓 Perfect for learning Java Swing, GUI design, or as a starting point for school management tools.
Made with ❤️ for students and educators.
