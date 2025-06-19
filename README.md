# PokeChef
Authors: Giovanni and Zara

---

## Overview

Briefly describe your game and its current implementation status for Part 2. Include:
- A 2–3 sentence summary of the game concept.
  - PokeChef is a top-down Pokemon-like game where you fight ingredients in order to collect them. The goal is to collect enough to create a dish, and then move onto the next level. 
- What has been implemented so far (e.g., pieces, board logic, collisions).
  - All game logic and UI

---

## Quickstart Guide

- The player is trying to: Fight and collect the ingredients to create dishes.
- The player can move: Up, down, left, and right. 
- Enemies will stop you by: Attacking you on collision and taking your health
- This will happen when an enemy is successful: When you lose all your health, you must restart the game
- Other game mechanics include: Health potion buff, shield buff

---

## Known Issues / Incomplete Features

- [ ] Feature not yet implemented: enemy chase
- [ ] Known bug: n/a
- [ ] Design limitation: n/a 

---

## Patterns Implemented
- Decorator pattern for enemies
- Factory pattern for buffs
- Observer pattern for overall MVC architecture

---

## Compile Instructions
- To compile and run this Maven-based JavaFX project, you’ll need:
  - JDK 21 installed and JAVA_HOME pointing to it 
  - Apache Maven (3.8.x or newer) on your PATH 
  - A terminal (bash, PowerShell, etc.)
- Run:
  - mvn clean compile
  - mvn javafx:run
  - mvn package
- after a successful build, your runnable JAR will be at:
  - target/COMP301-s125-game-project-1.0-SNAPSHOT-jar-with-dependencies.jar
- launch the packaged jar:
  - java -jar target/COMP301-s125-game-project-1.0-SNAPSHOT-jar-with-dependencies.jar
