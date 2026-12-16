import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class App {
    public static Scanner sc = new Scanner(System.in);
    
    public static int lecturaSegura(){
        int r = 0 ; 
        boolean repetir = false;
        do {
            repetir = false;
            try {
                
                r = sc.nextInt();
                if ( r <0 ){
                    System.out.println("Introduce una opcion válida rey");
                }
            } catch (InputMismatchException e) {
                sc.next();
                System.out.println("introduce un número en condicione");
            }
        } while (repetir);
        return r ;
    }
    public static void main(String[] args) throws Exception {
        
        Random rand = new Random();
        Parking parking = new Parking();

        System.out.println("Bienvenido al parking Oseo, fundado por el bone: ");
        parking.inicializar(rand.nextInt(123457));
        
        boolean repetir = true; 
        int opcion ; 
        do {
            System.out.println("hora "+ parking.getHora());
            System.out.print("----------\n1: Entrada:\n2: salida\n3: Busca\n4: Mostrar PK\n5: Cerrar jornada\nIntroduzca opción: ");
            opcion = lecturaSegura();
            try {
                switch (opcion) {
                    case 1:
                        System.out.print("Introduzca el tipo de vehiculo: 1 coche, 2 moto, 3 furgo: ");
                        int tipo = lecturaSegura();
                        System.out.print("Introduzca matricula: ");
                        int matricula = lecturaSegura();
                        sc.nextLine();
                        System.out.print("Introduzca hora de entrada (formato xx:xx):");
                        LocalTime horaEntrada = LocalTime.parse(sc.nextLine());
                        if(parking.introducirVehiculo(horaEntrada, matricula, tipo)){
                            System.out.println("vehiculo correctamente añadido al parking");
                        } else {
                            System.out.println("No hay plazas disponibles");
                        }
                        break;
                    case 2:
                        System.out.print("introduce matricula: ");
                        matricula = lecturaSegura();
                        sc.nextLine();
                        System.out.print("introduce hora de salida (formato xx:xx): ");
                        LocalTime horaSalida = LocalTime.parse(sc.nextLine());
                        System.out.println(parking.sacarVehiculo(matricula, horaSalida)); 
                        break;
                    case 3:
                        System.out.print("introduce matricula: ");
                        matricula = lecturaSegura();
                        System.out.println(parking.buscar(matricula)); 
                        break;
                    case 4:
                        System.out.print(parking.toString());
                        break;
                    case 5:
                        repetir = false;
                        break;

                    default:
                        System.out.println("introduce opcion correcta");
                        break;
                }
            } catch (HoraErroneaFullException e) {
                System.out.println(e);
            } catch ( MatriculaRepetidaFullException e ){
                System.out.println(e);
            } catch ( DateTimeParseException e ){
                System.out.println("introduce la hora en el formato requerido porfi pls ");
            }
        } while (repetir);
        System.out.println(parking.cierreJornada());
    }
}
