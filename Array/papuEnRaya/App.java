import java.util.InputMismatchException;
import java.util.Scanner;

public class App {
    public static Scanner sc = new Scanner(System.in);
    public static int turno = 1;

    public static int lecturaSegura(int maximo){
        int r = 0 ; 
        boolean repetir = false; 
        do {
            repetir = false ;
            try {
                r = sc.nextInt();
                if ( r >= maximo  || r < 0){
                    System.out.print("un numero valido: ");
                    repetir = true;
                }
            } catch (InputMismatchException e) {
                repetir = true ; 
                sc.next();
                System.out.print("introduce un número válido:");
            }
        } while (repetir);
        return  r ; 
    }


    public static void main(String[] args) {
        boolean repetir = true ;
        Tablero tablero1 = new Tablero(); 
        
        int x ; 
        Jugador jugadorActual;//aux

        System.out.println("Hola jugadores, bienvenidos a conecta 4");
        System.out.print("Como se llama jugador1 : ");
        String nombre = sc.nextLine();
        Jugador jugador1 = new Jugador("\033[97;41m O \033[0m", nombre);
        System.out.print("Como se llama jugador2 : ");
        nombre = sc.nextLine();
        Jugador jugador2 = new Jugador("\033[97;44m 0 \033[0m" ,nombre);

        do {
            if ( turno%2 == 0 ){
                jugadorActual = jugador1;
            } else {
                jugadorActual = jugador2;
            }
            System.out.printf("Turno de %s: %d\n",nombre,turno);
            System.out.println(tablero1.toString());
            System.out.print("Elije columna: ");
            x = lecturaSegura(tablero1.getTableroX());

            if ( tablero1.columnaLLena(x)){
                System.out.println("Elije otra columna.");
            } else {
                tablero1.meterFicha( x ,jugadorActual);
                if (tablero1.comprobarWin()){
                    System.out.print(tablero1.toString());
                    System.out.println("\n Enhorabuena has ganado "+jugadorActual.getNombre());
                    repetir = false;
                }
                turno++;
            }
            
            
        } while (repetir);
    }
}