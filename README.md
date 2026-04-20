 # Treasure Hunt Game

A Java Swing based Treasure Hunt simulation where three hunters compete to maximize profit using shortest path and knapsack algorithms.

---

## Overview

This project simulates a treasure hunting competition between **Luffy, Law, and Blackbeard**.  
Each hunter is randomly assigned a destination and must travel through the shortest path while maximizing profit from treasures.

---

## Features

- Interactive GUI built using Java Swing
- Create nodes and directed weighted edges visually
- Random bag capacity assignment for nodes
- Mark special locations:
  - East-Blue (Source)
  - Cave
  - Mountain-Top
  - Sea-Floor
- Random destination assignment to hunters
- Shortest path calculation using Dijkstra's Algorithm
- Treasure optimization using:
  - 0/1 Knapsack (Cave & Mountain)
  - Fractional Knapsack (Sea-Floor)
- Fuel and food cost calculation
- Winner declaration based on maximum profit

---

## Algorithms Used

- Graph Data Structure
- Dijkstra's Algorithm
- 0/1 Knapsack
- Fractional Knapsack
- Object-Oriented Programming

---

## Tech Stack

- Java
- Java Swing

---

## Screenshots

### Main GUI

<img src="https://github.com/user-attachments/assets/7a615c78-d2ea-4a0c-8b1b-bc54e39af241" width="700"/>

### Graph and Nodes

<img src="https://github.com/user-attachments/assets/04b6ece9-07a9-4f8b-b6ce-938c1bddbbd0" width="500"/>

### Simulation Result

<img src="https://github.com/user-attachments/assets/345c098d-0391-4e6c-a8f5-85f3a9e25db0" width="600"/>

---

## How to Run

1. Open project in IntelliJ IDEA / Eclipse / NetBeans  
2. Compile all Java files  
3. Run:

```java
TreasureHuntGUI.java

```

 ## Future Improvements & Author

- Better UI design
- Save / Load graph
- Animations
- More treasure locations
- Statistics dashboard

**Author:** Raju Kushwaha
