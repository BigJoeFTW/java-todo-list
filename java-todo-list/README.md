# Java To-Do List

A simple command-line to-do list app written in Java. You can add tasks, mark them as done, and delete them. Tasks are saved to a file, so they're still there the next time you open the app.

## Features

- Add, view, complete, and delete tasks
- Saves tasks automatically to `tasks.txt`
- Handles invalid input without crashing

## How to run it

You need the Java JDK (version 11 or newer) installed.

```bash
cd src
javac *.java
java Main
```

## Example

```
=== Java To-Do List ===

1. View tasks
2. Add a task
3. Mark a task as done
4. Delete a task
5. Quit
Choose an option: 1
Your tasks:
1. [x] Finish Java homework
2. [ ] Update GitHub profile
```

## What I learned

- Object-oriented programming with classes (`Task`, `TaskManager`, `Main`)
- Using `ArrayList` to store data
- Reading and writing files with `java.nio.file`
- Handling user input with `Scanner` and catching errors

## Ideas for the future

- Add due dates and sort tasks by date
- Add priority levels (high, medium, low)
- Build a graphical version with JavaFX
