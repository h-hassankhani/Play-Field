# PlayField

Ein einfaches Java-Programm, das einen Spieler (`X`) auf einem zweidimensionalen Spielfeld bewegt.

## Spielfeld

Das Spielfeld ist ein zweidimensionales `String`-Array:

- `"X"` ist die Position des Spielers.
- `"."` ist ein leeres Feld.
- Der Zugriff auf ein Feld erfolgt mit `playField[y][x]`.

```
. . . . .
. . X . .
. . . . .
```

## Methoden

| Methode | Beschreibung |
|---------|--------------|
| `getPlayerPositon(playField)` | Gibt die Position des Spielers als `{x, y}` zurück. Wird kein Spieler gefunden, wird `null` zurückgegeben. |
| `movePlayerLeft(playField, step)` | Bewegt den Spieler um `step` Felder nach links. |
| `movePlayerRight(playField, step)` | Bewegt den Spieler um `step` Felder nach rechts. |
| `movePlayerUp(playField, step)` | Bewegt den Spieler um `step` Felder nach oben. |
| `movePlayerDown(playField, step)` | Bewegt den Spieler um `step` Felder nach unten. |
| `printField(playField)` | Gibt das Spielfeld in der Konsole aus. |

Würde der Spieler das Spielfeld verlassen oder ist `step` null oder negativ, bleibt der Spieler an seiner Position.

## Ausführen

```
javac PlayField.java
java PlayField
```

Die `main`-Methode bewegt den Spieler nacheinander ein Feld nach links, drei Felder nach rechts, ein Feld nach oben und zwei Felder nach unten und gibt nach jedem Schritt das Spielfeld aus.
