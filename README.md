# DoorDasH

A turn-based JavaFX board game. Choose a side, navigate a 100-cell board, and reach cell 99 with at least 1,000 energy. You can spend energy on a powerup before rolling, so getting to the finish and having enough energy to win are two separate decisions.

[Run the game](#run-the-game) · [Explore the engine](#explore-the-engine)

![DoorDasH board after a turn, with the player panels, action buttons, and game log visible](docs/game-board.png)

## Run the game

Install **JDK 17 or later** and **Maven 3.9 or later**. From the repository root:

```bash
mvn clean verify
mvn javafx:run
```

Maven resolves JavaFX and packages the board, card, and character CSVs. The game opens in a desktop window. Choose a side and play against the computer or take turns with a second player on the same device. Press **R** to roll and **P** to use a powerup before you roll, or use the buttons. After a match, you can rematch with the same settings or return to the menu to change your side or mode.

The [shell launcher](run.sh) is also available for macOS and Linux if you already have a compatible JavaFX SDK. Set `JAVAFX_HOME` to the SDK directory and run `bash run.sh`.

## Explore the engine

| Start here | What it handles |
| --- | --- |
| [Game.java](src/game/engine/Game.java) | Turn order, dice rolls, powerup costs, and win conditions |
| [Board.java](src/game/engine/Board.java) | Board generation, movement, and landing effects |
| [DataLoader.java](src/game/engine/dataloader/DataLoader.java) | Loading and parsing game content from CSV |
| [GameController.java](src/game/gui/controller/GameController.java) | Connecting JavaFX controls to the engine and displaying turn results |

The [engine tests](tests/game/engine/GameTest.java) cover both starting roles and what happens when a frozen player takes a turn. They run without opening a JavaFX window.

DoorDasH is an educational project and is unaffiliated with DoorDash, Inc.
