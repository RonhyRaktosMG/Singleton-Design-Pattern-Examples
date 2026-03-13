# Singleton Design Pattern – Java Examples

This repository contains **five small Java applications** that all demonstrate the **Singleton design pattern** in different contexts:

- `card-game` – shared game state and score
- `notification-viewer` – central notification store for a UI
- `playlist-maker` – playlist collection shared between UI components
- `theme-selector` – application‑wide theme configuration
- `volume-manager` – global volume state

Each sub‑project is a minimal, self‑contained example that can be compiled and run independently.

---

## 1. The Singleton Pattern (Quick Reminder)

A **Singleton** ensures that **only one instance** of a class can exist and provides a **global access point** to that instance.

Typical (lazy) implementation in Java:

- **Private static field** that holds the single instance.
- **Private constructor** to prevent instantiation from outside the class.
- **Public static `getInstance()`** method that creates the instance on first use and then always returns the same one.

In these examples, the classes

- `GameManager`
- `NotificationManager`
- `PlaylistManager`
- `ThemeManager`
- `VolumeManager`

are all intended to be **singletons** that centralize state for their respective domains.

---

## 2. Repository Structure

At the top level you will find five folders, one for each example application:

- `card-game/`
- `notification-viewer/`
- `playlist-maker/`
- `theme-selector/`
- `volume-manager/`

Each of these sub‑projects has a similar layout:

- `compile.sh` – helper shell script to compile the project
- `bin/` – output directory for compiled `.class` files
- `src/` – all Java source files for that example

Inside `src/`, every project contains a `Main.java` class with a `main` method that serves as entry point, plus one or more packages holding the Singleton and UI classes.

---

## 3. Example 1 – `card-game`

**Goal:** centralize game state (teams scores and status) in a single `GameManager` instance that any part of the game can consult or modify.

### Key classes

- `src/game/GameManager.java`
- `src/Main.java`

### Singleton implementation

Relevant parts of `GameManager`:

- Static field `private static GameManager instance;`
- Static accessor:
  - `public static GameManager getInstance()`
  - Creates the instance only once if `instance == null`, otherwise returns the already created instance.

`Main` obtains the manager via

```java
GameManager manager = GameManager.getInstance();
```

and then configures the game state with methods like `setGameStatus`, `setTeam1Score`, `setTeam2Score`. The `toString()` method prints the current state.

---

## 4. Example 2 – `notification-viewer`

**Goal:** manage all notifications in a central `NotificationManager` singleton and display them in a Swing UI.

### Key classes

- `src/notification/NotificationManager.java`
- `src/ui/MainWindow.java`
- `src/ui/widgets/NotificationViewerWidget.java`
- `src/Main.java`

### Singleton implementation

`NotificationManager`:

```java
NotificationManager manager = NotificationManager.getInstance();
manager.addNotification("Alerte Ronhy Raktos");
manager.addNotification("Mise à jour");
manager.addNotification("Devoir terminé");
```

The Swing UI (`MainWindow` + `NotificationViewerWidget`) can then read from the **same** `NotificationManager` instance to display these notifications.


## 5. Example 3 – `playlist-maker`

**Goal:** store a list of songs in one central `PlaylistManager` singleton that a Swing UI can inspect and manipulate.

### Key classes

- `src/playlist/PlaylistManager.java`
- `src/ui/MainWindow.java`
- `src/ui/widgets/PlaylistViewerWidget.java`
- `src/Main.java`

### Singleton implementation

`PlaylistManager`:

```java
PlaylistManager manager = PlaylistManager.getInstance();
manager.add("Mahaleo", "Jamba");
manager.add("Lala", "Tsara");
manager.add("ok", "SI");
```

Then the Swing UI (main window + widget) connects to the same `PlaylistManager` instance to show the content.


## 6. Example 4 – `theme-selector`

**Goal:** maintain application‑wide UI configuration (theme name and font size) in a `ThemeManager` singleton.

### Key classes

- `src/theme/ThemeManager.java`
- `src/ui/MainWindow.java`
- `src/ui/widgets/ThemeSelectorWidget.java`
- `src/Main.java`

### Singleton implementation

`ThemeManager` :

```java
new MainWindow();
System.out.println("Application started");
```

The UI can obtain the single `ThemeManager` instance using `ThemeManager.getInstance()` and update or read the theme settings globally.

---

## 7. Example 5 – `volume-manager`

**Goal:** represent global volume state in a `VolumeManager` singleton that any part of the application can modify or query.

### Key classes

- `src/volume/VolumeManager.java`
- `src/Main.java`

### Singleton implementation

`VolumeManager`:

VolumeManager manager1 = VolumeManager.getInstance();
manager1.incrementCurrentVolume();
System.out.println(manager1);

VolumeManager manager2 = VolumeManager.getInstance();
manager2.incrementCurrentVolume();
System.out.println(manager2);
Both `manager1` and `manager2` refer to the same underlying object, so the second print shows the volume increased twice.

---

## 8. How to Compile and Run the Examples

Each sub‑project contains a `compile.sh` script customized for that module. On Linux and macOS, you can run:

```bash
cd card-game
chmod +x compile.sh
./compile.sh
java -cp bin Main
```
Repeat for each example, replacing `card-game` with:

- `notification-viewer`
- `playlist-maker`
- `theme-selector`
- `volume-manager

## 9. Summary

This repository offers **five concrete, visual examples** of the Singleton pattern applied to different concerns: game state, notifications, playlists, themes, and volume. Each module keeps the code intentionally small, so you can focus on how and why a single shared instance is created and used throughout an application.

Use these examples as a starting point to experiment with alternative Singleton implementations, thread‑safety techniques, and better separation of concerns in larger projects.
