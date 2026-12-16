import java.util.Random;

public class Tablero {
    private final int TAMANIO = 8;
    private int minas = 10 ;
    private Celda[][] tCeldas = new Celda[TAMANIO][TAMANIO];

    public void rellenaTablero() {
        for (int i = 0; i < tCeldas.length; i++) {
            for (int j = 0; j < tCeldas.length; j++) {
                CeldaSegura celdaSegura = new CeldaSegura();
                tCeldas[i][j] = celdaSegura;
            }
        }
        Random rand = new Random();
        int x;
        int y;
        while (minas != 0) {
            x = rand.nextInt(8);
            y = rand.nextInt(8);
            if (!tCeldas[x][y].esMina()) {
                CeldaMina c1 = new CeldaMina();
                minas--;
                tCeldas[x][y] = c1;
                sumarColindantes(c1, x, y);
            }

        }

    }

    public void sumarColindantes(Celda celda, int x, int y) {

        if (x + 1 < 8 && y - 1 >= 0 && !tCeldas[x + 1][y - 1].esMina()) { // up izq
            tCeldas[x + 1][y - 1].sumarse();
        }
        if (x + 1 < 8 && !tCeldas[x + 1][y].esMina()) { // up
            tCeldas[x + 1][y].sumarse();
        }
        if (x + 1 < 8 && y + 1 < 8 && !tCeldas[x + 1][y + 1].esMina()) { // up der
            tCeldas[x + 1][y + 1].sumarse();
        }
        if (y - 1 >= 0 && !tCeldas[x][y - 1].esMina()) { // mid izq
            tCeldas[x][y - 1].sumarse();
        }
        if (y + 1 < 8 && !tCeldas[x][y + 1].esMina()) { // mid der
            tCeldas[x][y + 1].sumarse();
        }
        if (x - 1 >= 0 && y - 1 >= 0 && !tCeldas[x - 1][y - 1].esMina()) { // down izq
            tCeldas[x - 1][y - 1].sumarse();
        }
        if (x - 1 >= 0 && !tCeldas[x - 1][y].esMina()) { // down
            tCeldas[x - 1][y].sumarse();
        }
        if (x - 1 >= 0 && y + 1 < 8 && !tCeldas[x - 1][y + 1].esMina()) { // down der
            tCeldas[x - 1][y + 1].sumarse();
        }

    }

    public boolean descubir(int x, int y) {
        tCeldas[y][x].setOculta(false);
        if (tCeldas[y][x].esMina()) {
            return true;
        } else {
            if ( tCeldas[y][x].getMinasColindantes() == 0 ){
                minas0(x, y);
            }   
            
            return false;
        }
    }

    public void bandera(int x, int y) {
        tCeldas[y][x].togleBandera();
    }

    // si las de alrededor son 0 pues las mostra tambien;
    public void minas0(int x, int y) {
        if (x + 1 < 8 && y - 1 >= 0 && !tCeldas[x + 1][y - 1].esMina()) { // up izq
            tCeldas[x + 1][y - 1].setOculta(false);
        }
        if (x + 1 < 8 && !tCeldas[x + 1][y].esMina()) { // up
            tCeldas[x + 1][y].setOculta(false);
        }
        if (x + 1 < 8 && y + 1 < 8 && !tCeldas[x + 1][y + 1].esMina()) { // up der
            tCeldas[x + 1][y + 1].setOculta(false);
        }
        if (y - 1 >= 0 && !tCeldas[x][y - 1].esMina()) { // mid izq
            tCeldas[x][y - 1].setOculta(false);
        }
        if (y + 1 < 8 && !tCeldas[x][y + 1].esMina()) { // mid der
            tCeldas[x][y + 1].setOculta(false);
        }
        if (x - 1 >= 0 && y - 1 >= 0 && !tCeldas[x - 1][y - 1].esMina()) { // down izq
            tCeldas[x - 1][y - 1].setOculta(false);
        }
        if (x - 1 >= 0 && !tCeldas[x - 1][y].esMina()) { // down
            tCeldas[x - 1][y].setOculta(false);
        }
        if (x - 1 >= 0 && y + 1 < 8 && !tCeldas[x - 1][y + 1].esMina()) { // down der
            tCeldas[x - 1][y + 1].setOculta(false);
        }
    }

    public boolean win(){
        int minasSeguras = TAMANIO*TAMANIO - minas ; 
        for (int i = 0; i < tCeldas.length; i++) {
            for (int j = 0; j < tCeldas.length; j++) {
                if ( !tCeldas[i][j].esMina() && !tCeldas[i][j].isOculta()){
                    minasSeguras--;
                }
            }
        }
        if (minasSeguras == 0 ){
            return true ;

        } else {
            return false ; 
        }
    }
    @Override
    public String toString() {
        String cadena = "";
        for (int i = 0; i < tCeldas.length; i++) {
            cadena += i + " |";
            for (int j = 0; j < tCeldas.length; j++) {
                cadena += " " + tCeldas[i][j].toString() + " ";
            }
            cadena += "\n";
        }
        cadena += "---------------------------\n";
        cadena += "  | 0  1  2  3  4  5  6  7  ";
        return cadena;
    }

}
