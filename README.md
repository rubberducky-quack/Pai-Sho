![Pai-Sho Board](src/main/resources/Pai-Sho-Board.png)

# Readme

moin guys, changing to english keeping it more coherent language wise 
 
have fun :)

***
## 📋 Project Management

This project was **managed and coordinated by me (Cenk Akyol)**. I was responsible for planning, task distribution, progress tracking, and team communication throughout the development process.

A detailed documentation of the planning and project management process can be found in the file:

> 📁 `src/main/resources/Projektmanagement.pdf`

This document includes:
- Task definitions and assignments
- Timeline
- Progress reviews and final integration steps

Feel free to check it out for a full overview of how the project was structured and executed.



***

## 🎴 Pai Sho Ruleset

This section outlines the custom rules and limitations for our version of Pai Sho used in this project.

### 🔒 General Limitations
- **No Gardens**: Garden tiles and related mechanics are excluded.
- **Only Basic & Special Stones**: No advanced or custom tiles beyond the defined sets.

---

### 🧱 Stone Types

| Type            | Description                                                              |
|------------------|--------------------------------------------------------------------------|
| **Standard Stones** | 7-10 basic tiles used in all game modes.                                 |
| **Special Stones**  | 3 randomly assigned special tiles per player (in applicable game modes). |

---

### 🎮 Game Modes

We support **three distinct game modes**, each with unique rules and win conditions:

#### 1. **Normal Mode**
- Only standard stones are allowed.
- Win by forming:
    - **Harmonies** (as defined in the Pai Sho wiki).
- No time or turn limits.

#### 2. **Blitz Mode**
- Fast-paced mode with a **maximum of 15 turns per player**.
- The player with the **highest score at the end** wins.
- Scoring is based on:
    - Number of harmonies

#### 3. **Special Mode**
- Each player receives **3 random special stones** in addition to the 7 standard ones.
- Special stones have unique movements.
- Victory conditions same as Normal Mode, but gameplay is more dynamic and unpredictable.

---

### 🌟 Special Stones

Here are the descriptions and movement patterns for the special stones:

1. **ChrysanthemumStone**
    - **Move Pattern**: Check for "double-L"-shape movement (2-2 pattern).

2. **JasminStone**
    - **Move Pattern**: Must be moving in a straight line (either horizontal or vertical) 1-3 steps.

3. **LilienStone**
    - **Move Pattern**: Check for "L"-shape movement (2-1 or 1-2 pattern).

4. **RockStone**
    - **Move Pattern**: RockStone cannot be moved or removed after placement!

5. **RoseStone**
    - **Move Pattern**: Diagonal move within max steps 5.

6. **Standard Stone**
    - **Move Pattern**: Can only move 1 step orthogonally.

---


