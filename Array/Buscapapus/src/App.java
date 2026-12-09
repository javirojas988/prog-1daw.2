import java.util.InputMismatchException;
import java.util.Scanner;

public class App {
    public static Scanner sc = new Scanner(System.in);
    public static  int lecturaSegura(String frase){
        int r = 0  ; 
        boolean repetir; 
        do {
            repetir = false;
            try {
                System.out.print(frase);
                r = sc.nextInt();
                if ( r < 0 || r > 7  ){
                    System.out.println("Repetir el numero virgo");
                    repetir = true;
                }
            } catch (InputMismatchException e) {
                sc.next();
                System.out.println("introduce un caracter valido");
                repetir = true;
            }
        } while (repetir);
        return r ;
    }
    public static void main(String[] args) throws Exception {
        int x ; 
        int y ; 
        int opcion; 
        Tablero t1 = new Tablero();
        t1.rellenaTablero();
        boolean repetir = true ;
        do {
            System.out.println(t1.toString());
            x = lecturaSegura("introduce cordenada x: ");
            y = lecturaSegura("introduce cordenada y: ");

            System.out.println("1.Descubir\n2.Bandera");
            do {
                opcion = lecturaSegura("elije: ");
            } while (opcion != 1 && opcion != 2);
            if ( opcion == 1 ){
                if(t1.descubir(x, y)){
                    System.out.println("perdiste");
                    repetir = false ; 
                }
            }else{
                t1.bandera(x, y);
            }
            if (t1.win()){
                repetir = false ; 
                System.out.println("Ganaste papero. .. :. . .: . . . .. ");
            }

        } while (repetir);
    }
}
