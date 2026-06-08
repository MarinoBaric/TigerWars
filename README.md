# 🐯 TigerWars

> A 2D survival game built with Java & JavaFX — eat or be eaten in the jungle.

TigerWars is a top-down 2D game where you control a tiger navigating a vast jungle world. Hunt down smaller tigers to grow in size, collect scattered meat to power up, and avoid the bigger predators that will end your reign. Eliminate every rival tiger to claim the title of King of the Jungle.

---

## Gameplay

| Mechanic | Description |
|---|---|
| **Eat smaller tigers** | Collide with an NPC tiger smaller than you to consume it and grow |
| **Avoid bigger tigers** | Getting caught by a larger tiger ends the game |
| **Collect meat** | Scattered across the world — picking it up grows your tiger |
| **NPC AI** | Enemy tigers roam the world autonomously and bounce off each other |
| **Win condition** | Eliminate all 5 enemy tigers |
| **Lose condition** | Get eaten by a bigger tiger |

---

## Controls

| Key | Action |
|---|---|
| `W` / `↑` | Move up |
| `S` / `↓` | Move down |
| `A` / `←` | Move left |
| `D` / `→` | Move right |

---

## Tech Stack

- **Language:** Java 17+
- **UI Framework:** JavaFX
- **IDE:** VS Code (Java Extension Pack)
- **World size:** 3000 × 3046 px scrolling map

---

## Project Structure

```
tigerwars/
├── src/
│   ├── Game2D.java          # Application entry point, game loop, collision logic
│   ├── GameWorld.java       # Scrolling world, viewport, collectables
│   ├── Player.java          # Player-controlled tiger
│   ├── NPC.java             # Enemy tiger with world-space movement
│   ├── NPCController.java   # Background thread driving NPC movement
│   ├── Collectable.java     # Meat pickups with randomised growth multipliers
│   ├── GameObject.java      # Shared base class for all entities
│   ├── tiger_sprite.png
│   ├── jungle_sprite.png
│   └── meat.png
├── bin/                     # Compiled .class files
└── .vscode/
    └── settings.json
```

---

## Getting Started

### Prerequisites

- Java 17 or higher
- JavaFX SDK (if not bundled with your JDK)
- VS Code with the [Java Extension Pack](https://marketplace.visualstudio.com/items?itemName=vscjava.vscode-java-pack)

### Run in VS Code

1. Clone the repository:
   ```bash
   git clone https://github.com/MarinoBaric/TigerWars.git
   cd TigerWars/tigerwars
   ```

2. Open the `tigerwars` folder in VS Code.

3. Make sure JavaFX is on the module path. In `.vscode/settings.json` verify `java.project.referencedLibraries` points to your JavaFX lib jars.

4. Open `src/Game2D.java` and click **Run** (or press `F5`).

### Run from terminal

```bash
# Compile
javac --module-path /path/to/javafx/lib --add-modules javafx.controls,javafx.fxml -d bin src/*.java

# Run
java --module-path /path/to/javafx/lib --add-modules javafx.controls,javafx.fxml -cp bin Game2D
```

> Replace `/path/to/javafx/lib` with the actual path to your JavaFX SDK `lib` directory.

---

## Contributors

| GitHub | Name |
|---|---|
| [@eg9789](https://github.com/eg9789) | Eldin Grebović |
| [@MateoJosip22](https://github.com/MateoJosip22) | Mateo Josipovic |
| [@MarinoBaric](https://github.com/MarinoBaric) | Marino Baric |

---

## License

This project is for educational purposes. Feel free to fork and build on it.
