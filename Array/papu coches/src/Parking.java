import java.util.Random;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;

public class Parking {
    private LocalTime hora = LocalTime.of(8, 0);
    private final int PISOS = 3;
    private final int PLAZAS = 8;
    private double recaudacionDiaria = 0.00 ; 
    private Vehiculo[][] lVehiculo = new Vehiculo[PISOS][PLAZAS];

    public void inicializar(int matricula) {
        Random rand = new Random();

        int random;
        Vehiculo vehiculoAux;
        boolean repetir;

        for (int i = 0; i < 8; i++) {
            matricula++;
            random = rand.nextInt(3);
            if (random == 0) {
                Coche coche1 = new Coche(matricula, hora);
                vehiculoAux = coche1;
            } else if (random == 1) {
                Moto moto1 = new Moto(matricula, hora);
                vehiculoAux = moto1;
            } else {
                Furgo furgo1 = new Furgo(matricula, hora);
                vehiculoAux = furgo1;
            }
            do {
                repetir = false;
                int planta = rand.nextInt(PISOS);
                int plaza = rand.nextInt(PLAZAS);

                if (vehiculoAux.puedeAparcar(planta) && lVehiculo[planta][plaza] == null) {
                    lVehiculo[planta][plaza] = vehiculoAux;
                } else {
                    repetir = true;
                }
            } while (repetir);
        }
    }

    public Parking() {

    }

    @Override
    public String toString() {
        String r = "";
        for (int i = 0; i < PISOS; i++) {
            r += " -Piso: " + (i + 1) + " \n";

            for (int j = 0; j < PLAZAS; j++) {
                if (lVehiculo[i][j] == null) {
                    r += " [ . ]";
                } else {
                    r += " " + lVehiculo[i][j].getSimbolo();
                }
                // if ( lVehiculo[plantas][plazas] == )
            }
            r += "\n";

        }
        return r;
    }

    //
    public void setHora(LocalTime hora) throws HoraErroneaFullException {
        if (hora.isBefore(this.hora)) {
            throw new HoraErroneaFullException();
        }
        this.hora = hora;
    }

    public boolean introducirVehiculo(LocalTime horaEntrada, int matricula, int tipoVehiculo) {
        Vehiculo vehiculoAux;
        chequearMatricula(matricula);

        tipoVehiculo--;
        if (tipoVehiculo == 0) {
            Coche coche1 = new Coche(matricula, horaEntrada);
            vehiculoAux = coche1;
        } else if (tipoVehiculo == 1) {
            Moto moto1 = new Moto(matricula, horaEntrada);
            vehiculoAux = moto1;
        } else {
            Furgo furgo1 = new Furgo(matricula, horaEntrada);
            vehiculoAux = furgo1;
        }
        for (int i = 0; i < PISOS; i++) {
            for (int j = 0; j < PLAZAS; j++) {
                if (vehiculoAux.puedeAparcar(i) && lVehiculo[i][j] == null) {
                    setHora(horaEntrada);
                    lVehiculo[i][j] = vehiculoAux;
                    return true;
                }
            }
        }
        return false;
    }

    public void chequearMatricula(int matricula) throws MatriculaRepetidaFullException {
        for (int i = 0; i < PISOS; i++) {
            for (int j = 0; j < PLAZAS; j++) {
                if (lVehiculo[i][j] != null && lVehiculo[i][j].getMatricula() == matricula) {
                    throw new MatriculaRepetidaFullException();
                }
            }
        }
    }

    public String buscar(int matricula) {
        for (int i = 0; i < PISOS; i++) {
            for (int j = 0; j < PLAZAS; j++) {
                if (lVehiculo[i][j] != null && lVehiculo[i][j].getMatricula() == matricula) {
                    return lVehiculo[i][j].toString();
                }
            }
        }
        return "no hay resultados. ";
    }

    public String sacarVehiculo(int matricula, LocalTime horaSalida){
        for (int i = 0; i < PISOS; i++) {
            for (int j = 0; j < PLAZAS; j++) {
                if ( lVehiculo[i][j] != null && lVehiculo[i][j].getMatricula() == matricula){
                    setHora(horaSalida);
                    
                    String r = lVehiculo[i][j].toString() ; 

                    long minutos = ChronoUnit.MINUTES.between(lVehiculo[i][j].getHoraEntrada(), horaSalida);
                    double importe = minutos*lVehiculo[i][j].getTarifa();
                    recaudacionDiaria += importe ;
                    lVehiculo[i][j] = null;
                    return r + "| hora salida: "+horaSalida+ "\n minutos totales: "+ minutos + "\n Importe a pagar:"+ String.format("%.2f",importe)+"\n Recaudación del dia: "+String.format("%.2f", recaudacionDiaria);
                    // to string +hora salida+ minutos totales + importe a pagar 2 decimales +  recaudaciondel dia + quitar de la plaza
                }
            }
        }
        return "no esta este vehiculo en nuestro parking" ; 
    }
    public LocalTime getHora() {
        return hora;
    }
    public String cierreJornada(){
        String resumenDelCierre = "--------------------------CIERRE---------------------------\n| Hora del cierre: "+hora+"\n| Total recaudado: "+String.format("%.2f", recaudacionDiaria)+"\n";
        int contador = 0;
        resumenDelCierre += "------------------------------------------------------------\nVehiculos que dormiran dentro.\n";
        for (int i = 0; i < PISOS; i++) {
            
            for (int j = 0; j < PLAZAS; j++) {
                if ( lVehiculo[i][j] != null){
                    contador++;
                    resumenDelCierre+= contador+". | "+lVehiculo[i][j].toString()+"\n";
                }
            }
        }
        return resumenDelCierre;
    }
    
}