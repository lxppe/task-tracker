# Task Tracker

A simple task management application built with Java, featuring an interactive terminal interface and JSON data persistence.

## Features

- Create and list tasks.
- Update task status.
- Remove tasks by ID.
- Automatically generate task IDs.
- Save and load tasks using JSON.

## Technologies

\<p align="left">   \<img src="[https://cdn.jsdelivr.net/gh/devicons/devicon@latest/icons/java/java-original.svg](https://cdn.jsdelivr.net/gh/devicons/devicon@latest/icons/java/java-original.svg)" width="50" alt="Java"/>   \<img src="[https://cdn.jsdelivr.net/gh/devicons/devicon@latest/icons/maven/maven-original.svg](https://cdn.jsdelivr.net/gh/devicons/devicon@latest/icons/maven/maven-original.svg)" width="50" alt="Maven"/>   \<img src="[https://img.shields.io/badge/Gson-JSON%20Library-4285F4?style=for-the-badge](https://img.shields.io/badge/Gson-JSON%20Library-4285F4?style=for-the-badge)" height="28" alt="Gson"/> \</p>

- **Java 21** — Application development.
- **Maven** — Dependency management.
- **Gson** — JSON serialization and deserialization.

## Getting Started

**Requirements:** JDK 21 or later and Maven.

1. Clone the repository:

   ```bash
   git clone https://github.com/lxppe/task-tracker.git
   ```

2. Open the project in your preferred Java IDE.

3. Run `Main.java`.

## Project Structure

| Class            | Responsibility          |
| ---------------- | ----------------------- |
| `Main`           | Terminal interface      |
| `Task`           | Task data model         |
| `TaskStatus`     | Task status enumeration |
| `TaskService`    | Task management logic   |
| `TaskRepository` | JSON data persistence   |

## Author

[GitHub](https://github.com/lxppe)
