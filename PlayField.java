public class PlayField {

    public static void main(String[] args) {
        String[][] playField = {
            { ".", ".", ".", ".", "." },
            { ".", ".", "X", ".", "." },
            { ".", ".", ".", ".", "." }
        };

        printField(playField);

        movePlayerLeft(playField, 1);
        printField(playField);

        movePlayerRight(playField, 3);
        printField(playField);

        movePlayerUp(playField, 1);
        printField(playField);

        movePlayerDown(playField, 2);
        printField(playField);
    }

    public static int[] getPlayerPositon(String[][] playField) {
        for (int y = 0; y < playField.length; y++) {
            for (int x = 0; x < playField[y].length; x++) {
                if ("X".equals(playField[y][x])) {
                    return new int[] { x, y }; // [0] = x, [1] = y
                }
            }
        }
        return null; // Spieler nicht gefunden
    }

    public static void movePlayerLeft(String[][] playField, int step) {
        int[] pos = getPlayerPositon(playField);
        if (pos == null || step <= 0) {
            return; // Spieler nicht gefunden oder ungültiger Schritt
        }

        int posi_x = pos[0];
        int posi_y = pos[1];
        int neuX = posi_x - step;

        if (neuX < 0) {
            return; // Rand erreicht -> nicht bewegen
        }

        playField[posi_y][posi_x] = ".";
        playField[posi_y][neuX] = "X";
    }

    public static void movePlayerRight(String[][] playField, int step) {
        int[] pos = getPlayerPositon(playField);
        if (pos == null || step <= 0) {
            return;
        }

        int posi_x = pos[0];
        int posi_y = pos[1];
        int neuX = posi_x + step;

        if (neuX >= playField[posi_y].length) {
            return; // Rand erreicht -> nicht bewegen
        }

        playField[posi_y][posi_x] = ".";
        playField[posi_y][neuX] = "X";
    }

    public static void movePlayerUp(String[][] playField, int step) {
        int[] pos = getPlayerPositon(playField);
        if (pos == null || step <= 0) {
            return;
        }

        int posi_x = pos[0];
        int posi_y = pos[1];
        int neuY = posi_y - step;

        if (neuY < 0 || posi_x >= playField[neuY].length) {
            return; // Rand erreicht -> nicht bewegen
        }

        playField[posi_y][posi_x] = ".";
        playField[neuY][posi_x] = "X";
    }

    public static void movePlayerDown(String[][] playField, int step) {
        int[] pos = getPlayerPositon(playField);
        if (pos == null || step <= 0) {
            return;
        }

        int posi_x = pos[0];
        int posi_y = pos[1];
        int neuY = posi_y + step;

        if (neuY >= playField.length || posi_x >= playField[neuY].length) {
            return; // Rand erreicht -> nicht bewegen
        }

        playField[posi_y][posi_x] = ".";
        playField[neuY][posi_x] = "X";
    }

    public static void printField(String[][] playField) {
        for (String[] row : playField) {
            System.out.println(String.join(" ", row));
        }
        System.out.println();
    }
}
