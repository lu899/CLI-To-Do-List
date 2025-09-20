

# Java GUI To-Do List

A simple graphical To-Do List application written in Java using Swing. This project allows users to manage their daily tasks efficiently with an intuitive GUI: add, view, mark as complete/incomplete, and delete tasks, all with persistent storage in a CSV file.

## Features
- Modern Java Swing GUI
- Add new tasks with descriptions
- View all tasks with their status (completed or not)
- Mark tasks as completed or uncompleted (with strikethrough effect)
- Delete individual tasks
- Clear all tasks
- Save tasks to a CSV file
- Load tasks from a CSV file (file is created automatically when saving the first task)
- Tooltips and keyboard shortcuts (e.g., press Enter to add a task)

## Project Structure
```
README.md
bin/
	App.class
	Task.class
	TasksCSV.class
	ToDoList.class
	RoundedButton.class
lib/

	App.java
	Task.java
	TasksCSV.java
	ToDoList.java
	RoundedButton.java
	trash-bin.png
```

## Getting Started

### Prerequisites
- Java Development Kit (JDK) 8 or higher

### Compilation
Compile the Java source files from the `src` directory:

```sh
javac -d bin src/*.java
```

### Running the Application
Run the main application from the `bin` directory:

```sh
java -cp bin App
```

## Usage
- Use the text field and Add button (or press Enter) to add tasks.
- Click the checkbox to mark a task as complete/incomplete (completed tasks are shown with strikethrough).
- Click the trash bin icon to delete a task.
- Use the Clear All button to remove all tasks.
- Tasks are saved to a CSV file (`Tasks.csv`) for persistence.
- If the CSV file does not exist, it will be created automatically when you save your first task.

## Code Overview
- `App.java`: Main GUI application, handles user interaction and layout.
- `Task.java`: Represents a single task with an ID, description, and status.
- `TasksCSV.java`: Handles saving and loading tasks to/from a CSV file.
- `ToDoList.java`: Manages the list of tasks and related operations.
- `RoundedButton.java`: Custom button with rounded corners for a modern look.

## License
This project is licensed under the MIT License.
