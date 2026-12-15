# Library Management System (Java Swing)

## Requirements
- JDK 11 or newer (`java -version` and `javac -version` should both work)
- VS Code with the **Extension Pack for Java** (Microsoft)

## Run in VS Code
1. File > Open Folder... and choose the `LibraryManagementSystem` folder (not `src`).
2. Wait for the Java extension to finish loading (bottom-right status).
3. Open `src/main/Main.java` and click **Run** above `public static void main`,
   or press **F5** and pick "Run Library Management System".

## Run from a terminal
- Windows: `run.bat`
- macOS / Linux: `./run.sh`

## Project layout
```
LibraryManagementSystem/
├── .vscode/ (settings.json, launch.json)
├── src/
│   ├── main/Main.java
│   ├── model/LibraryItem.java, Book.java
│   ├── service/LibraryService.java
│   └── ui/LibraryManagementGUI.java
└── bin/ (compiled classes)
```

## Troubleshooting
- "Run" button missing: open the folder root, not a sub-folder, and reinstall the Java extension pack.
- Window doesn't appear on Linux/WSL: you need a desktop/X server; Swing can't open a window headless.
