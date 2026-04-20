# Treasure Hunt Game

A Java Swing based Treasure Hunt simulation where three hunters compete to maximize profit using shortest path and knapsack algorithms.

## Features

- Interactive GUI built with Java Swing
- Create nodes and directed weighted edges visually
- Random bag capacity assignment for nodes
- Mark special locations:
  - East-Blue (Source)
  - Cave
  - Mountain-Top
  - Sea-Floor
- Random destination assignment to hunters:
  - Luffy
  - Law
  - Blackbeard
- Shortest path calculation using Dijkstra's Algorithm
- Treasure optimization using:
  - 0/1 Knapsack (Cave, Mountain)
  - Fractional Knapsack (Sea-Floor)
- Profit calculation based on:
  - Treasure value
  - Fuel cost
  - Food cost
- Winner declaration

## Algorithms Used

- Graph Data Structure
- Dijkstra's Algorithm
- 0/1 Knapsack
- Fractional Knapsack
- Object Oriented Programming

## Tech Stack

- Java
- Java Swing

## Screenshots

### Main GUI
<img width="2008" height="1442" alt="Gui" src="https://github.com/user-attachments/assets/7a615c78-d2ea-4a0c-8b1b-bc54e39af241" />
<img width="1172" height="1324" alt="graph2" src="https://github.com/user-attachments/assets/04b6ece9-07a9-4f8b-b6ce-938c1bddbbd0" />



### Simulation Result
<img width="1152" height="844" alt="SimulationResult2" src="https://github.com/user-attachments/assets/345c098d-0391-4e6c-a8f5-85f3a9e25db0" />


## How to Run

1. Open project in IntelliJ IDEA / Eclipse / NetBeans
2. Compile all Java files
3. Run:

```java
TreasureHuntGUI.java
