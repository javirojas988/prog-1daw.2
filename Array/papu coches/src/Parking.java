import java.util.Random;
import java.time.LocalTime ; 
public class Parking {
    private LocalTime  hora = LocalTime.of(8,0) ;
    private final int PISOS = 3 ; 
    private final int  PLAZAS = 8 ;
    private Vehiculo[][] lVehiculo = new Vehiculo[PISOS][PLAZAS];

    public void inicializar(int matricula){
        Random rand = new Random();
        
        int random; 
        Vehiculo vehiculoAux ; 
        boolean repetir; 

        for (int i = 0; i < 8; i++) {
            matricula++; 
            random = rand.nextInt(3);
            if ( random == 0 ){
                Coche coche1 = new Coche(matricula, hora);
                vehiculoAux = coche1;
            } else if ( random == 1 ){
                Moto moto1 = new Moto(matricula, hora);
                vehiculoAux = moto1;
            } else {
                Furgo furgo1 = new Furgo(matricula, hora);
                vehiculoAux = furgo1;
            }
            do {
                repetir = false ;
                int planta = rand.nextInt(PISOS);
                int plaza = rand.nextInt(PLAZAS);

                if (  vehiculoAux.puedeAparcar(planta) && lVehiculo[planta][plaza]==null){
                    lVehiculo[planta][plaza] = vehiculoAux;
                } else {
                    repetir = true; 
                }
            } while (repetir);
        }
    }
    public Parking(){
        
    }
    @Override
    public String toString() {
        String r = "";
        for (int i = 0; i < PISOS; i++) {
            r += " -Piso: "+(i+1)+" \n";

            for (int j = 0; j < PLAZAS; j++) {
                if ( lVehiculo[i][j] == null ){
                    r += " [ . ]";
                } else {
                    r += " " + lVehiculo[i][j].getSimbolo();
                }
                // if ( lVehiculo[plantas][plazas] == )
            }
            r+= "\n";
            
        }
        return r ;
    }
}