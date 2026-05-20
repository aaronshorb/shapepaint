# ShapePaint

> ShapePaint is a Java Swing drawing application for creating and manipulating simple shapes. <br>
It supports drawing, selecting, moving, copying, pasting, deleting, grouping, ungrouping, and undo/redo operations.

![ShapePaint Screenshot](screenshot/shapepaint_screenshot.png)

## Features

- Draw rectangles, ellipses, and triangles
- Choose primary and secondary colors
- Apply filled, outlined, or filled-and-outlined shading
- Select and move one or more shapes
- Copy, paste, and delete selected shapes
- Group and ungroup shapes
- Undo and redo drawing, movement, paste, delete, group, and ungroup actions

## How To Run

Requirements:

- Java 17 or newer
- Maven

Build the project:

```bash
mvn clean package
```

Run the application:

```bash
java -jar target/shapepaint-1.0.0.jar
```

## Object-Oriented Patterns Used

- Command pattern for user actions and undo/redo history
- Static factory pattern for centralized shape creation through `ShapeFactory`
- Strategy pattern for shape rendering behavior
- Observer pattern for repainting the canvas when the shape list changes
- Composite pattern for grouped shapes
- Singleton pattern for the shared paint canvas instance

## Project Structure

```text
src/
  controller/   User commands, command history integration, and UI event wiring
  model/        Shape data, application state, drawing behavior, and persistence state
  view/         Swing UI, canvas rendering, mouse handling, and event names
```
