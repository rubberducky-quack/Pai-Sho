![Pai-Sho Board](src/main/resources/Pai-Sho-Board.png)

# Readme

moin guys, changing to english keeping it more coherent language wise 
 
have fun :)

***

## Einzelaufgaben

***
### 📋 Project Management (Cenk)

This project was **managed and coordinated by me (Cenk Akyol)**. I was responsible for planning, task distribution, progress tracking, and team communication throughout the development process.

A detailed documentation of the planning and project management process can be found in the file:

> 📁 `src/main/resources/Projektmanagement.pdf`

This document includes:
- Task definitions and assignments
- Timeline
- Progress reviews and final integration steps

Feel free to check it out for a full overview of how the project was structured and executed.

***
### Build Tooling & CI/CD Automation (Gianni)



*   *CI/CD Pipeline Design (GitLab CI/CD):*
    *   Authored a comprehensive ⁠ .gitlab-ci.yml ⁠ with 4 distinct stages and 7 parallel jobs to automate the full software lifecycle.
    *   Integrated automated security scanning (SAST, Dependency Scanning) and code quality analysis directly into the pipeline.
    *   Configured jobs to build and push versioned Docker images to the GitLab Container Registry.
    *   Created an ⁠ archive_job ⁠ to automatically produce and store versioned ⁠ .jar ⁠ artifacts for release.

*   *Build & Dependency Management (Maven):*
    *   Established a standard Maven project structure, managing all 7 dependencies and 10 plugins for a reproducible build.
    *   Configured the ⁠ pom.xml ⁠ to package the application into a self-contained, executable ⁠ .jar ⁠ file.

*   *Containerization (Docker):*
    *   Wrote a multi-stage ⁠ Dockerfile ⁠ to create a lightweight, optimized production image of the Java application.
    *   Designed a ⁠ docker-compose.yml ⁠ for a reproducible local development environment (pending RaspPi4 Implementation).

*   *Automated Code Quality (Qodana):*
    *   Integrated Qodana for static analysis.
    *   Systematically analyzed and *refactored the codebase to reduce actionable warnings from 25 down to zero*, significantly improving code health and maintainability.

*   *Advanced Troubleshooting & Environment Hardening:*
    *   *Diagnosed and resolved a cascade of complex, layered CI/CD failures.* The investigation included:
        1.  Fixing a Maven build lifecycle error that prevented security scans.
        2.  Isolating a runner-specific network block by using ⁠ curl ⁠ and Java network debugging (⁠ -Djavax.net.debug=all ⁠) to prove the root cause was a ⁠ User-Agent ⁠ based firewall policy at the infrastructure level.
        3.  Resolving a build portability bug by explicitly defining the ⁠ maven-compiler-plugin ⁠ version, making the ⁠ pom.xml ⁠ robust and environment-agnostic.


***

### SpectatorMode (To-Nhu-Vanessa)
*Feature Description
- I introduced a new Spectator Mode that allows viewers to observe the current game state in real time without participating in the gameplay
- Implements the Observer Pattern to keep spectators updated automatically when the game state changes

*New Classes
- SpectatorView: Implements the GameObserver interface. The class listens for changes to the GameState and outputs formatted representation of the current state to the console 
 - GameObserver(Interface): Defines the method "onGameStateChanged(Game state)" which is triggered whenever the state is updated

*Changes to Exisisting Classes
- GameState: Extended to support a list of observes and methods to register as well as unregister them. Triggers onGameStateChanged aswell on every relevant update
- GameLoopController: Automatically registers a SpectatorView as an observer during game initialization in Main

*Technical Highlights
- SpectatorView listens to changes in the GameState and prints a summary to the console whenever the game updates
- Summary includes: Current Player, Last placed tile + it's position as well as the last Move (from-> to)
- Instead of printing a full game board again, a clean and readable summary is shown (GameBoard would just print the current board again which would be "extra used" space)
- The feature was designed using the Observer Pattern, so any number of viewers can register to be notified of state changes


***

### 🎴 Pai Sho Ruleset

This section outlines the custom rules and limitations for our version of Pai Sho used in this project.

#### 🔒 General Limitations
- **No Gardens**: Garden tiles and related mechanics are excluded.
- **Only Basic & Special Stones**: No advanced or custom tiles beyond the defined sets.

---

## Gruppenaufgaben

***

#### 🧱 Stone Types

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




