# Space Invaders Game

A feature-rich Space Invaders game built with Java Swing, demonstrating advanced object-oriented design, event-driven architecture, and professional software development practices.

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat&logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/Swing-007396?style=flat&logo=java&logoColor=white)
![Git](https://img.shields.io/badge/Git-F05032?style=flat&logo=git&logoColor=white)

## 🎮 Features

### Core Gameplay
- **Real-time gameplay** with smooth 50 FPS animation
- **Shooter controls** with arrow keys for movement
- **Continuous shooting** mechanic with cooldown system
- **Collision detection** between bullets and invaders
- **Game over mechanic** when invaders reach the shooter

### Scoring System
- **Point tracking** with 10 points per invader destroyed
- **Persistent high score** using file I/O (`highscore.dat`)
- **Visual score display** showing current score and high score
- **New high score detection** with special notification

### Power-Up System
- **Dynamic power-up spawning** with configurable drop rates
- **Three power-up types:**
  - 🔴 **Rapid Fire** - Increased shooting rate
  - 🔵 **Multi-Shot** - Fire 3 bullets simultaneously
  - 🟢 **Slow Invaders** - Reduced enemy speed
- **Timed effects** with automatic expiration (10 seconds default)
- **Visual effect indicators** on screen

### Customization System
- **Menu-driven customization** with comprehensive options:
  - **Shooter sprites** - 3 preset images + custom URL
  - **Invader sprites** - 3 preset images + custom URL
  - **Bullet types** - Triangle, Circle, Square, Image
  - **Background music** - 3 tracks with looping playback
  - **Power-up configuration** - Toggle, drop rate, duration

### Game Over & Restart
- **Professional game over screen** with semi-transparent overlay
- **Final score display** with new high score celebration
- **Restart functionality** (Press 'R' to restart)
- **Complete state reset** on restart

## 🏗️ Architecture & Design Patterns

### Design Patterns
- **Observer Pattern** - `PropertyChangeListener` for power-up event handling
- **Separation of Concerns** - Distinct classes for rendering, logic, and input
- **Event-Driven Architecture** - Timer-based game loop with action listeners
- **Singleton Pattern** - Centralized game state management

### Code Organization
```
src/spaceinvaders/
├── Main.java                    # Entry point
├── SpaceInvadersUI.java         # Game state & coordination
├── PaintingActions.java         # All rendering logic
├── ListenerActions.java         # Input handling & game updates
├── ImageSelection.java          # Sprite management
├── GameExceptions.java          # Error handling
├── audio/
│   ├── MusicPlayer.java         # Audio playback
│   └── MusicException.java      # Audio error handling
├── menu/
│   ├── GameMenuBar.java         # Main menu coordinator
│   ├── BulletMenu.java          # Bullet customization
│   ├── ShooterMenu.java         # Shooter sprite selection
│   ├── InvaderMenu.java         # Invader sprite selection
│   ├── MusicMenu.java           # Music selection
│   └── PowerUpMenu.java         # Power-up configuration
├── powerups/
│   ├── PowerUpManager.java      # Power-up lifecycle management
│   ├── PowerUp.java             # Individual power-up objects
│   └── PowerUpType.java         # Power-up type enumeration
└── resources/
    ├── *.png                    # Sprite images
    └── music/*.wav              # Audio tracks
```

### Key Technical Implementations

#### 1. Event-Driven Power-Up System
Uses `PropertyChangeSupport` to decouple power-up events from game logic:
```java
// PowerUpManager notifies listeners without tight coupling
propertyChangeSupport.firePropertyChange("powerUpCollected", null, type);
```

#### 2. Frame-Based Game Loop
```java
Timer timer = new Timer(20, this); // 50 FPS (20ms per frame)
```

#### 3. Collision Detection
Rectangle-based intersection for bullet-invader and shooter-invader collisions.

#### 4. Persistent Storage
High scores saved to local file with automatic load/save on startup/update.

## 🚀 How to Run

### Prerequisites
- Java Development Kit (JDK) 11 or higher
- Terminal/Command Prompt

### Compilation & Execution

```bash
# Clone the repository
git clone https://github.com/samrakshanadhikari/spaceinvaders.git
cd spaceinvaders

# Compile
javac -d bin -sourcepath src src/spaceinvaders/Main.java src/spaceinvaders/*.java src/spaceinvaders/*/*.java

# Copy resources to bin
cp -r src/spaceinvaders/resources bin/spaceinvaders/

# Run
java -cp bin spaceinvaders.Main
```

### Controls
- **← →** Arrow Keys - Move shooter left/right
- **Spacebar** - Shoot (hold for continuous fire)
- **R** - Restart game (after game over)

### Menu Options
Access customization through the menu bar:
- **Shooter** → Change shooter appearance
- **Invader** → Change invader appearance
- **Bullet** → Change bullet style
- **Music** → Select background music
- **Power-Ups** → Configure power-up settings

## 🛠️ Technologies & Tools

| Category | Technologies |
|----------|-------------|
| **Language** | Java 11+ |
| **GUI Framework** | Swing, AWT |
| **Design Patterns** | Observer, Separation of Concerns |
| **Audio** | Java Sound API (WAV format) |
| **I/O** | File I/O for persistence |
| **Version Control** | Git with feature branch workflow |

## 📊 Development Process

### Git Workflow
Followed professional Git practices with feature branch workflow:
- ✅ **4 feature branches** with focused development
- ✅ **--no-ff merges** to preserve branch history
- ✅ **Atomic commits** with descriptive messages
- ✅ **Conventional commit format** (feat:, chore:, fix:)

### Feature Development Timeline
1. **Menu System** - Comprehensive customization UI
2. **Continuous Shooting** - Improved gameplay mechanics
3. **Power-Up System** - Dynamic gameplay enhancements
4. **Scoring & Game Over** - Complete game loop

## 🎯 Key Achievements

- ✅ **Clean architecture** with separation of concerns
- ✅ **Observer pattern** for decoupled event handling
- ✅ **Persistent data** with file I/O
- ✅ **Real-time gameplay** with smooth animations
- ✅ **Comprehensive customization** via menu system
- ✅ **Professional Git history** with feature branches

## 📸 Screenshots

<!-- TODO: Add gameplay screenshots/GIFs here -->
*Screenshots coming soon! Game features scoring, power-ups, and customizable sprites.*

## 🎓 Learning Outcomes

This project demonstrates:
- Object-oriented programming with Java
- Event-driven architecture design
- Design pattern implementation (Observer, Separation of Concerns)
- GUI development with Swing/AWT
- Game loop and real-time rendering
- State management and persistence
- Professional version control with Git

## 📝 Future Enhancements

Potential improvements:
- [ ] Lives system (3 lives instead of instant game over)
- [ ] Progressive difficulty (faster spawn rate as score increases)
- [ ] Enemy firing mechanics
- [ ] More power-up types (shield, extra life)
- [ ] Leaderboard with multiple high scores
- [ ] Sound effects for actions (shooting, collision, power-up)
- [ ] Unit tests with JUnit

## 👨‍💻 Author

**Samrakshyan Adhikari**
- GitHub: [@samrakshanadhikari](https://github.com/samrakshanadhikari)
- LinkedIn: [Samrakshyan Adhikari](https://www.linkedin.com/in/samrakshyan-adhikari-625473269/)
- Portfolio: [samrakshanadhikari.github.io](https://samrakshanadhikari.github.io/Mywebsite.repo/)

## 📄 License

This project is open source and available for educational purposes.

---

⭐ **If you found this project interesting, please consider starring the repository!**
