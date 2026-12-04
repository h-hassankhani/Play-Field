# PlayField

Deutsch | [فارسی](README.fa.md)

Ein kleines Konsolenspiel in Java: Ein Spieler (`X`) bewegt sich mit den Tasten `w`, `a`, `s` und `d` über ein 10 × 10 Spielfeld.

## Spielfeld

Das Spielfeld ist ein zweidimensionales `String`-Array:

- `"X"` ist die Position des Spielers.
- `"."` ist ein leeres Feld.
- Der Zugriff auf ein Feld erfolgt mit `playField[y][x]`.

```
. . . . . . . . . .
. . . . . . . . . .
. . X . . . . . . .
. . . . . . . . . .
```

## Steuerung

| Taste | Aktion |
|-------|--------|
| `w` | nach oben |
| `s` | nach unten |
| `a` | nach links |
| `d` | nach rechts |
| `0` | Spiel beenden |

Am Rand des Spielfelds bleibt der Spieler stehen, statt das Spielfeld zu verlassen.

## Methoden

| Methode | Beschreibung |
|---------|--------------|
| `createPlayField(playField)` | Füllt das Spielfeld mit leeren Feldern (`"."`). |
| `setPlayerPositionXY(playField, x, y)` | Setzt den Spieler auf die Startposition. |
| `getPlayerPositon(playField)` | Gibt die Position des Spielers als `{x, y}` zurück, oder `{-1, -1}`, wenn kein Spieler gefunden wird. |
| `movePlayerLeft/Right/Up/Down(playField, step)` | Bewegt den Spieler um `step` Felder, wenn das Ziel noch im Spielfeld liegt. |
| `printPlayField(playField)` | Gibt das Spielfeld in der Konsole aus. |

## Ausführen

```
javac PlayField.java
java PlayField
```

## Was ich dabei gelernt habe

- Zweidimensionale Arrays und der Zugriff mit `[y][x]`
- Programm in kleine Methoden aufteilen
- Eingaben mit `Scanner` und `switch` verarbeiten
- Einen Fehler finden und beheben: Ohne Prüfung am Rand stürzte das Programm mit einer `ArrayIndexOutOfBoundsException` ab. Jetzt wird vor jeder Bewegung geprüft, ob das Ziel noch im Spielfeld liegt.
