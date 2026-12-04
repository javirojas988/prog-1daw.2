public class Tablero {

    private int tableroX = 7; // fila
    private int tableroY = 6; // colum
    private String relleno;

    private Jugador[][] tablero = new Jugador[tableroY][tableroX];

    public Tablero() {

    }

    public int getTableroX() {
        return tableroX;
    }

    public int getTableroY() {
        return tableroY;
    }

    public void setRelleno(String relleno) {
        this.relleno = relleno;
    }

    public void meterFicha(int x, Jugador jugador) {
        for (int i = tableroY - 1; i >= 0; i--) {
            if (tablero[i][x] == null) {
                tablero[i][x] = jugador;
                i = -1;
            }
        }
    }

    public boolean columnaLLena(int x) {
        boolean llena = true;
        for (int i = 0; i < tableroY; i++) {
            if (tablero[i][x] == null) {
                llena = false;
            }
        }
        return llena;
    }

    // --
    public boolean comprobarWin() {
        boolean win = false;
        int auxiliarDeGanar;
        Jugador jugadorAux;
        for (int i = tableroY - 1; i >= 0; i--) { // f
            for (int j = tableroX - 1; j >= 0; j--) {

                if (tablero[i][j] != null) {

                    jugadorAux = tablero[i][j];

                    // Horizontal ---
                    auxiliarDeGanar = 0;
                    if (j + 4 <= tableroX ) {
                        for (int W = j; W < j + 4; W++) {
                            if (tablero[i][W] != null && jugadorAux == tablero[i][W]) {
                                win = true;
                                auxiliarDeGanar++;
                                if (auxiliarDeGanar == 4) {
                                    return true;
                                }
                            } else {
                                win = false;
                                W = j + 4; // sale
                            }

                        }
                    }

                    // Vertical |
                    auxiliarDeGanar = 0;
                    if (i - 4 >= -1) {
                        for (int W = i; W > i - 4; W--) {
                            if (tablero[W][j] != null && jugadorAux == tablero[W][j]) {
                                win = true;
                                auxiliarDeGanar++;
                                if (auxiliarDeGanar == 4) {
                                    return true;
                                }
                            } else {
                                win = false;
                                W = i - 4; // sale
                            }

                        }
                    }

                    // diagonal /
                    auxiliarDeGanar = 0;
                    if (i - 4 >= 0-1 && j + 4 <= tableroX ) {
                        for (int W = 0; W < 4; W++) {
                            if (tablero[i-W][j+W] != null && jugadorAux == tablero[i-W][j+W]) {
                                win = true;
                                auxiliarDeGanar++;
                                if (auxiliarDeGanar == 4) {
                                    return true;
                                }
                            } else {
                                win = false;
                                W = 5 ;// sale
                            }
                        }
                    }

                    // diagonal \
                    auxiliarDeGanar = 0;
                    if (i + 4 <= tableroY && j + 4 <= tableroX ) {
                        for (int W = 0; W < 4; W++) {
                            if (tablero[i+W][j+W] != null && jugadorAux == tablero[i+W][j+W]) {
                                win = true;
                                auxiliarDeGanar++;
                                if (auxiliarDeGanar == 4) {
                                    return true;
                                }
                            } else {
                                win = false;
                                W = 5; // sale
                            }
                        }
                    }
                }
            }
        }
        return win;
    }

    @Override
    public String toString() {
        String tableroString = "";
        for (int i = 0; i < tableroY; i++) {
            tableroString = tableroString + "\n" + i + " | ";
            for (int j = 0; j < tableroX; j++) {
                if (tablero[i][j] != null) {
                    tableroString = tableroString + tablero[i][j].toString();
                } else {
                    tableroString = tableroString + " - ";
                }
            }

        }
        tableroString = tableroString + "\n__|______________________\n  |  0  1  2  3  4  5  6";
        return tableroString;
    }
}