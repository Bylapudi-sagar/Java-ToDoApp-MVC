# 📝 Java Swing To-Do List App (MVC Architecture)

## 📌 Overview
This project is a **Java Swing Desktop Application** that allows users to manage a To-Do list.  
It is built using **MVC architecture** to keep the code clean, maintainable, and professional.

## 🎯 Features
- **Add tasks** to your list.
- **Edit tasks** directly from the list.
- **Delete tasks** easily.
- **Persistent storage** — tasks are saved to `tasks.txt` and loaded automatically when the app restarts.
- **Scroll bar support** for long lists.

## 🛠 Technologies Used
- **Java SE** (JDK 8+)
- **Swing** for GUI
- **AWT** for layouts & components
- **File I/O** for saving and loading tasks
- **MVC Design Pattern** for clean separation of concerns

## 📂 Project Structure

src/
└── com/
└── todoapp/
├── model/
│ ├── Task.java
│ └── TaskManager.java
├── view/
│ └── ToDoView.java
├── controller/
│ └── ToDoController.java
└── Main.java
tasks.txt # Auto-created to store tasks

## 🚀 How to Run
1. Open **Eclipse** or **IntelliJ IDEA**.
2. Create a **Java Project** and copy the above folder structure.
3. Ensure packages are correctly set:
   - `com.todoapp.model`
   - `com.todoapp.view`
   - `com.todoapp.controller`
4. Run `Main.java`.

## 🖥 Example Usage
1. **Add Task**  
   - Type `Buy groceries` in the input box → Click **Add Task**  
   ✅ Task appears in the list.
2. **Edit Task**  
   - Select `Buy groceries` → Click **Edit Task** → Change to `Buy milk` → Click OK.  
   ✅ Task updates in the list.
3. **Delete Task**  
   - Select a task → Click **Delete Task**  
   ✅ Task is removed from the list.
4. **Persistent Storage**  
   - Close the app, reopen, and tasks remain saved in `tasks.txt`.

## 🧠 MVC Architecture Explanation
- **Model (`Task`, `TaskManager`)** → Manages data, saves & loads from file.
- **View (`ToDoView`)** → Displays the GUI, no business logic.
- **Controller (`ToDoController`)** → Handles user actions, updates model & refreshes view.

## 📜 Sample tasks.txt Content
  
  Buy groceries
Complete Java Swing project
