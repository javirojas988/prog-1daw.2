import java.util.Random;

public class TableroBarcos {

    private final int TAMANIO_X = 10;
    private final int TAMANIO_Y = 10;

    private Barco[][] tableroBarcos = new Barco[TAMANIO_Y][TAMANIO_X];

    // solo se hará una vez
    public void meterBarcos(Barco barco) {
        int aleatorioX;
        int aleatorioY;
        int horizontal;
        boolean repetir = false;

        // repetir hasta que sea posible meterlo
        do {
            boolean sepuede = true;
            repetir = false;
            aleatorioX = (int) (Math.random() * TAMANIO_X);
            aleatorioY = (int) (Math.random() * TAMANIO_Y);
            horizontal = (int) (Math.random() * 1);

            if (horizontal == 1) { // pa el lado misma Y pero y le sumamos en x

                // bucle para ver si hay alguien en el camino
                if (aleatorioX + barco.getTamanio() < TAMANIO_Y) {
                    for (int i = aleatorioX; i < aleatorioX + barco.getTamanio(); i++) {
                        if (tableroBarcos[aleatorioY][i] == null) {
                            sepuede = true;
                        } else {
                            sepuede = false;
                            i = 1000000;
                        }
                    }
                }

                // si cumple no hay nadie y cabe , sino repite
                if (aleatorioX + barco.getTamanio() < TAMANIO_X && sepuede) { // si su aleatorio x + tamanio si cabe
                    for (int i = aleatorioX; i < aleatorioX + barco.getTamanio(); i++) {

                        tableroBarcos[aleatorioY][i] = barco;

                    }
                } else {
                    repetir = true;
                }

            } else { // pa abajo misma x pero y le sumamos en y

                // bucle para ver si hay alguien en el camino
                if (aleatorioX + barco.getTamanio() < TAMANIO_Y) {
                    for (int i = aleatorioX; i < aleatorioX + barco.getTamanio(); i++) {
                        if (tableroBarcos[i][aleatorioX] == null) {
                            sepuede = true;
                        } else {
                            sepuede = false;
                            i = 1000000;
                        }
                    }
                }

                // si cumple no hay nadie y cabe , sino repite
                if (aleatorioX + barco.getTamanio() < TAMANIO_Y && sepuede) { // si su aleatorio x + tamanio si cabe
                    for (int i = aleatorioX; i < aleatorioX + barco.getTamanio(); i++) {

                        tableroBarcos[i][aleatorioX] = barco;

                    }
                } else {
                    repetir = true;
                }
            }

        } while (repetir);

        // random 1 o 2 para decidir si horizontal o vertical /HECHO
        // random 1 numero random con premiza que sea tamanio x/y menos su tamanio para
        // que no choque con el borde
        // HECHO
        // apartir de ese numero sumar +1 hasta alcanzar su tamanio /HECHO
    }

    public String recibirAtaque(int x, int y, Tablero tablero) {
        if (tableroBarcos[y][x] != null) {
            tableroBarcos[y][x].setImpactos(tableroBarcos[y][x].getImpactos() + 1);
            tableroBarcos[y][x].chequearEstado();

            if (tableroBarcos[y][x].isHundido()) {
                tableroBarcos[y][x] = null;
                return "¡HUNDIDO!";

            } else {
                tablero.tocado(x, y);
                tableroBarcos[y][x] = null;
                return "¡TOCADO!";

            }
        } else {
            tablero.fallo(x, y);
            return "¡AGUAAA!";
        }
        // MIRAR SI HA DADO Y SE LO MANDA AL PRINTEADOR YYY SUMAMOS A RESPECTIVO BARCO

        // igualmamos a null , mandamos a pintar

    }

}
