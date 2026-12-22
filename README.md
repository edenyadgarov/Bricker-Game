
# Bricker – 2D Brick-Breaking Game

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![OOP](https://img.shields.io/badge/Object_Oriented_Programming-00599C?style=for-the-badge)
![Design Patterns](https://img.shields.io/badge/Design_Patterns-6A5ACD?style=for-the-badge)

## Project Overview

A 2D brick-breaking game developed in Java as part of the Object-Oriented Programming course at the Hebrew University of Jerusalem.

The project focuses on modular software architecture, object-oriented design, and interactive game mechanics using the DanoGameLab framework.

## Gameplay Preview

![Bricker Gameplay](gameplay.png)

## Game Features

- Keyboard-controlled paddle.
- Ball movement and collision detection.
- Brick destruction with special behaviors.
- Extra balls and additional paddles.
- Extra lives and turbo mode.
- Combined brick collision strategies.
- Victory, defeat, and game restart mechanisms.

## Design Patterns

| Design Pattern | Implementation |
|---|---|
| Strategy | Different brick collision behaviors |
| Factory | Dynamic creation of collision strategies |
| Composite | Combination of multiple special behaviors |

## Object-Oriented Programming Concepts

- Encapsulation
- Inheritance
- Polymorphism
- Abstraction
- Modular architecture
- Separation of responsibilities

## Project Structure

- `src/bricker/brick_strategies/` – collision strategies and factory.
- `src/bricker/brickerutils/` – constants and configuration.
- `src/gameobjects/` – game elements and their behaviors.
- `src/main/` – main game manager.
- `assets/` – images and sound effects.
- `lib/` – game engine dependency.

## Getting Started

### Requirements

- Java Development Kit (JDK)
- IntelliJ IDEA or another Java IDE
- DanoGameLab framework

### Running the Game

1. Open the project in IntelliJ IDEA.
2. Mark the `src` directory as Sources Root.
3. Add `DanoGameLab.jar` as a project library.
4. Set the working directory to the folder containing `assets`.
5. Run `main.BrickerGameManager`.

## Controls

| Key | Action |
|---|---|
| Left Arrow | Move paddle left |
| Right Arrow | Move paddle right |

Destroy all bricks without losing all your lives.

## Technologies

- Java
- DanoGameLab
- Object-Oriented Programming
- Software Design Patterns
- Event-Driven Programming

## Team Members

- Eden Molkandov
- Asaf Fluss

Developed as a collaborative academic project at the Hebrew University of Jerusalem.

Asset credits are provided in `assets/Attribution.txt`.
