public class Tablero {
    private static final String HIT = "\033[97;41 X \033[0m";
    private static final String MISS = "\033[97;43m O \033[0m";
    private static final String WATER = "\033[97;44m ~ \033[0m";

    private final int TAMANIO_X = 10;
    private final int TAMANIO_Y = 10;

    private String[][] tablero = new String[TAMANIO_Y][TAMANIO_X];
    
    public int getTAMANIO_X() {
        return TAMANIO_X;
    }
    public int getTAMANIO_Y() {
        return TAMANIO_Y;
    }

    public void rellenar() {
        for (int i = 0; i < TAMANIO_Y; i++) {
            for (int j = 0; j < TAMANIO_X; j++) {
                tablero[i][j] = WATER;
            }
        }
    }
    
    public void tocado(int x , int y){
        tablero[y][x] = HIT ; 
    }
    public void fallo(int x , int y ){
        tablero[y][x] = MISS; 
    }
    @Override
    public String toString() {
        String tableroString = "   0  1  2  3  4  5  6  7  8  9 ";
        
        for (int i = 0; i < TAMANIO_Y; i++) {
            tableroString = tableroString + "\n"+i+" ";
            for (int j = 0; j < TAMANIO_X; j++) {
                tableroString = "" + tableroString + tablero[i][j];
            }
            
        }
        return tableroString;
    }
}
