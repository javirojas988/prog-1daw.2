import java.util.InputMismatchException;
import java.util.Scanner;

public class App {
    public static int municion = 30 ;
    public static Scanner sc = new Scanner(System.in);
    public static int lecturaSegura(String frase){
        int r = 0 ; 
        boolean repetir = false;

        do {
            repetir = false ;
            try {
                System.out.print(frase);
                r = sc.nextInt() ;
                if ( r < 0){
                    System.out.println("introduce un número positivo");
                    repetir = true ; 
                }
            } catch (InputMismatchException e) {
                repetir = true;
                sc.next() ;
                System.out.println("introduce un número válido");
            }    
        } while (repetir);
        return  r ; 
    }


    public static void main(String[] args) throws Exception {
        int x ;
        int y ;
        Tablero tablero = new Tablero();
        TableroBarcos tableroBarcos = new TableroBarcos();
        Crucero crucero = new Crucero("Crucero", 3);
        tableroBarcos.meterBarcos(crucero);
        Submarino submarino = new Submarino("Submarino", 3);
        tableroBarcos.meterBarcos(submarino);
        Destructor destructor = new Destructor("Destructorrr", 2);
        tableroBarcos.meterBarcos(destructor);
        Portaviones portaviones = new Portaviones("PortaPLanes", 5);
        tableroBarcos.meterBarcos(portaviones);
        Acorazado acorazado = new Acorazado("Acorazaado", 4);
        tableroBarcos.meterBarcos(acorazado);

        
        System.out.println("Hola, bienvenido a tocado y hundido ");
        tablero.rellenar();
        do {
            
            System.out.println(tablero.toString());
            x = lecturaSegura("Elija cordenada x: ");
            y = lecturaSegura("Elija cordenada y: ");
            if ( x <=9 && y<=9){ 
                tableroBarcos.recibirAtaque(x, y, tablero);
                
            } else {
                System.out.println("introduce cords válidas");
            }

        } while (municion > 0);
    }
}
