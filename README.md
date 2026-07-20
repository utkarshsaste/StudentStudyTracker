# 📚 Student Study Tracker

A Java-based console application that helps students efficiently track their daily study sessions. Users can record study activities, view study history, generate summaries, and export logs to a CSV file for future analysis.

---

## 🚀 Features

- ✅ Add new study logs
- ✅ View all study records
- ✅ Export study logs to CSV
- ✅ Generate study summary by date
- ✅ Generate study summary by subject
- ✅ Simple menu-driven console interface
- ✅ Uses Java Collections Framework
- ✅ File handling for CSV export

---

## 🛠️ Tech Stack

- Java
- Java Collections Framework (ArrayList, TreeMap)
- Java File Handling (FileWriter)
- Java Time API (LocalDate)
- Object-Oriented Programming (OOP)

---

## 📂 Project Structure

```
StudentStudyTracker/
│
├── StudentStudyTracker.java
├── StudentStudyTracker.csv (Generated after export)
└── README.md
```

---

## 🏗️ Project Architecture

```
                +-----------------------+
                | StudentStudyTracker   |
                |       (Main)          |
                +-----------+-----------+
                            |
                            |
                    Creates StudyTracker
                            |
                +-----------v-----------+
                |     StudyTracker      |
                +-----------+-----------+
                            |
        ---------------------------------------------
        |        |         |          |              |
        |        |         |          |              |
 InsertLog  DisplayLog ExportCSV SummaryByDate SummaryBySubject
                            |
                            |
                    ArrayList<StudyLog>
                            |
                +-----------v-----------+
                |      StudyLog         |
                +-----------------------+
                | Date                  |
                | Subject               |
                | Duration              |
                | Description           |
                +-----------------------+
```

---

## 📋 Menu Options

```
1. Insert New Study Log
2. View Study Logs
3. Export Logs to CSV
4. Summary by Date
5. Summary by Subject
6. Exit
```

---

## 📸 Sample Output

```
-------------------------------------------
--- Welcome to Student Study Tracker ---
-------------------------------------------

1 : Insert new study log
2 : View all study log
3 : Export study log to CSV file
4 : Summary of study log by date
5 : Summary of study log by subject
6 : Exit the application
```

---

## 📄 CSV Export

The application exports all study records into:

```
StudentStudyTracker.csv
```

Example:

| Date | Subject | Duration | Description |
|------|----------|----------|-------------|
|2026-03-06|Java|2.5|Collections Practice|
|2026-03-06|Python|1.5|Solved Problems|

---

## 💡 Concepts Used

- Object-Oriented Programming
- Classes & Objects
- Constructors
- Encapsulation
- ArrayList
- TreeMap
- Iteration
- File Handling
- Exception Handling
- Java Time API
- Scanner Class

---

## ▶️ How to Run

### Compile

```bash
javac StudentStudyTracker.java
```

### Execute

```bash
java StudentStudyTracker
```

---

## 🎯 Learning Outcomes

- Developed a menu-driven Java console application.
- Applied OOP principles for modular and reusable code.
- Used Java Collections Framework for efficient data management.
- Implemented CSV export using Java File Handling.
- Generated analytical reports using TreeMap.
- Improved understanding of user input handling and exception management.

---

## 🔮 Future Enhancements

- GUI using JavaFX or Swing
- Database integration (MySQL)
- User Login Authentication
- Search study logs
- Edit/Delete study logs
- Weekly & Monthly Reports
- Charts and Analytics
- PDF Report Generation

---

## 👨‍💻 Author

**UTKARSH SHEKHAR SASTE**

