Java Area Calculation System

# Java Area Calculation System

![Java](https://img.shields.io/badge/Language-Java-orange)
![OOP](https://img.shields.io/badge/Paradigm-OOP-blue)
![CLI](https://img.shields.io/badge/Interface-CLI-black)

## 1. Project Overview

A console-based application that calculates the area of geometric shapes using Object-Oriented Programming (OOP), focusing on abstraction, inheritance, polymorphism, and exception handling in Java.

## 2. Functional Requirements

- Select a geometric shape (Circle or Rectangle).
- Enter the required dimensions.
- Calculate and display the area.
- Validate positive dimensions.
- Handle invalid user input.
- Navigate through an interactive menu.

## 3. Java Concepts Applied

| Concept | Implementation |
|---|---|
| Abstract Class | Define a common base class called `Shape`. |
| Inheritance | Create `Circle` and `Rectangle` using `extends`. |
| Polymorphism | Support different behaviors through a common method. |
| Method Overriding | Implement the area formula for each shape using `@Override`. |
| Encapsulation | Protect dimensions using `private`. |
| Constructor | Initialize and validate dimensions. |
| Scanner | Receive user input. |
| Switch | Select a geometric shape. |
| Do-while | Keep the menu active. |
| Try-catch | Handle exceptions. |
| Throw new | Reject invalid dimensions. |

## 4. Development Process

| Step | Implementation | Concept Applied |
|---|---|---|
| 1 | Create the abstract `Shape` class. | Abstraction |
| 2 | Create `Circle` and `Rectangle` subclasses. | Inheritance |
| 3 | Define private attributes and constructors. | Encapsulation |
| 4 | Implement `calculateArea()` differently in each subclass. | Method Overriding |
| 5 | Enable different area calculations through a common method. | Polymorphism |
| 6 | Create an interactive menu. | Scanner, Switch, Do-while |
| 7 | Validate dimensions and handle errors. | Exception Handling |

## 5. Class Architecture

```mermaid
classDiagram
    Shape <|-- Circle
    Shape <|-- Rectangle

    class Shape {
        <<abstract>>
        +calculateArea() double
    }

    class Circle {
        -double radius
        +Circle(double radius)
        +calculateArea() double
    }

    class Rectangle {
        -double width
        -double height
        +Rectangle(double width, double height)
        +calculateArea() double
    }
```

Both subclasses inherit the same abstract method but provide different implementations.

### Circle

```java
@Override
public double calculateArea() {
    return Math.PI * radius * radius;
}
```

### Rectangle

```java
@Override
public double calculateArea() {
    return width * height;
}
```

## 6. What I Learned

Through this project, I learned how abstraction, inheritance, method overriding, and polymorphism work together in Java.

- **Abstraction:** Define what a method must do without specifying its implementation.
- **Inheritance:** Extend a parent class to create specialized subclasses.
- **Method Overriding:** Implement the same method differently in each subclass.
- **Polymorphism:** Allow different objects to respond differently to the same method call.

This approach makes the application easier to maintain and extend with additional geometric shapes.

## 7. Program Menu

```text
AREA CALCULATED SYSTEM

1. Circle
2. Rectangle
3. Exit

Enter your choice:
```

## 8. Project Structure

```text
Java-Area-Calculation-System/
├── Main.java
├── Shape.java
├── Circle.java
├── Rectangle.java
└── README.md
```

## 9. How to Run

Compile the Java files:

```bash
javac *.java
```

Run the application:

```bash
java Main
```

## 10. Author

**Dulce de la Paz Ortiz**

[LinkedIn](https://www.linkedin.com/in/dulce-de-la-paz-ortiz-5bb7b9210/)
