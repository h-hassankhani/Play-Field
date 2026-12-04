import java.util.Scanner;

public class PlayField {

    //spielfeld erstellen
    public static void createPlayField(String[][] playField) {
        for (int i = 0; i < playField.length; i++) {
            for (int j = 0; j < playField[i].length; j++) {
                playField[i][j] = ".";
            }
        }
    }

    //spieler setzen
    public static void setPlayerPositionXY(String[][] playField, int posi_x, int posi_y) {
        playField[posi_y][posi_x] = "X";
    }

    //aktuelle x und y position des spielers ermitteln
    public static int[] getPlayerPositon(String[][] playField) {
        for (int y = 0; y < playField.length; y++) {
            for (int x = 0; x < playField[y].length; x++) {
                if (playField[y][x].equals("X")) {
                    return new int[] { x, y };
                }
            }
        }

        return new int[] { -1, -1 };
    }

    //spieler nach links bewegen
    public static void movePlayerLeft(String[][] playField, int step) {
        int posi_x = getPlayerPositon(playField)[0];
        int posi_y = getPlayerPositon(playField)[1];
        int neuX = posi_x - step;

        if (neuX < 0) {
            return; // Rand erreicht -> nicht bewegen
        }

        playField[posi_y][posi_x] = ".";
        playField[posi_y][neuX] = "X";
    }

    //spieler nach rechts bewegen
    public static void movePlayerRight(String[][] playField, int step) {
        int posi_x = getPlayerPositon(playField)[0];
        int posi_y = getPlayerPositon(playField)[1];
        int neuX = posi_x + step;

        if (neuX > playField[posi_y].length - 1) {
            return; // Rand erreicht -> nicht bewegen
        }

        playField[posi_y][posi_x] = ".";
        playField[posi_y][neuX] = "X";
    }

    //spieler nach oben bewegen
    public static void movePlayerUp(String[][] playField, int step) {
        int posi_x = getPlayerPositon(playField)[0];
        int posi_y = getPlayerPositon(playField)[1];
        int neuY = posi_y - step;

        if (neuY < 0) {
            return; // Rand erreicht -> nicht bewegen
        }

        playField[posi_y][posi_x] = ".";
        playField[neuY][posi_x] = "X";
    }

    //spieler nach unten bewegen
    public static void movePlayerDown(String[][] playField, int step) {
        int posi_x = getPlayerPositon(playField)[0];
        int posi_y = getPlayerPositon(playField)[1];
        int neuY = posi_y + step;

        if (neuY > playField.length - 1) {
            return; // Rand erreicht -> nicht bewegen
        }

        playField[posi_y][posi_x] = ".";
        playField[neuY][posi_x] = "X";
    }

    //konsole loeschen
    static void konsoleLoeschen() {
        System.out.print("\033[2J\033[3J\033[H");
        System.out.flush();
    }

    //spielfeld ausgeben
    public static void printPlayField(String[][] playField) {
        for (int i = 0; i < playField.length; i++) {
            for (int j = 0; j < playField[i].length; j++) {
                System.out.print(playField[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        String[][] playField = new String[10][10];

        konsoleLoeschen();

        //spielfeld erstellen
        createPlayField(playField);

        //spieler setzen
        setPlayerPositionXY(playField, 2, 2);

        //spielfeld ausgeben
        printPlayField(playField);

        Scanner scanner = new Scanner(System.in);
        String eingabe = "";

        while (!eingabe.equals("0")) {

            System.out.println("Steuerung: w (Oben), s (Unten), a (Links), d (Rechts), 0 (Beenden)");

            eingabe = scanner.nextLine();

            switch (eingabe) {
                case "w":
                    movePlayerUp(playField, 1);
                    break;

                case "s":
                    movePlayerDown(playField, 1);
                    break;

                case "a":
                    movePlayerLeft(playField, 1);
                    break;

                case "d":
                    movePlayerRight(playField, 1);
                    break;
            }

            konsoleLoeschen();
            //spielfeld ausgeben
            printPlayField(playField);

        }

        scanner.close();

    }

}
