
# CLI To-Do List

A simple command-line To-Do List application written in Java. This project allows users to manage their daily tasks efficiently by adding, viewing, marking as complete, and saving tasks to a CSV file for persistence.

## Features
- Add new tasks with descriptions
- View all tasks with their status (completed or not)
- Mark tasks as completed
- Save tasks to a CSV file
- Load tasks from a CSV file (file is created automatically when saving the first task)

## Project Structure
```
README.md
bin/
	App.class
	Task.class
	TasksCSV.class
	ToDoList.class
lib/
src/
	App.java
	Task.java
	TasksCSV.java
	ToDoList.java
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
- Follow the on-screen prompts to add, view, or complete tasks.
- Tasks are saved to a CSV file (e.g., `Tasks.csv`) for persistence.
- If the CSV file does not exist, it will be created automatically when you save your first task.

## Code Overview
- `App.java`: Entry point of the application, handles user interaction.
- `Task.java`: Represents a single task with an ID, description, and status.
- `TasksCSV.java`: Handles saving and loading tasks to/from a CSV file.
- `ToDoList.java`: Manages the list of tasks and related operations.

## License
This project is licensed under the MIT License.
