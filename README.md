# PokeChef
Authors: Giovanni and Zara

---

## Overview

Briefly describe your game and its current implementation status for Part 2. Include:
- A 2–3 sentence summary of the game concept.
  - PokeChef is a top-down Pokemon-like game where you fight ingredients in order to collect them. The goal is to collect enough to create a dish, and then move onto the next level. 
- What has been implemented so far (e.g., pieces, board logic, collisions).
  - Pieces, board logic.

---

## Quickstart Guide

- The player is trying to: *[insert game objective here]*  Fight and collect the ingredients to create dishes.
- The player can move: *[describe allowed directions/actions]* Up, down, left, and right. 
- Enemies will stop you by: *[describe enemy behavior]*  Attacking you on collision and taking your health
- This will happen when an enemy is successful: *[e.g., game over, lose points]*  Start level over
- Other game mechanics include: *[e.g., buffs, traps, gravity, etc.]* Health potion buff, slow potion nerf

---

## Known Issues / Incomplete Features

- [ ] Feature not yet implemented: *[e.g., enemy AI pathfinding]*  enemy movement, health and slow potions, player selection, image to show completed meal
- [ ] Known bug: *[e.g., player occasionally walks through walls]*  cannot start game over at title screen after completing once
- [ ] Design limitation: *[e.g., treasure only appears in top row for now]* score only shows number for now instead of inventory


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
