import java.time.LocalTime;
import java.time.temporal.ChronoUnit;

public class Vehiculo {
    private int matricula ; 
    private LocalTime horaEntrada;
    private double tarifa ; 

    public double calcularImporte(LocalTime horaSalida){
        // HS tiene q ser menos q HE ya controlado
        return ChronoUnit.MINUTES.between(this.horaEntrada, horaSalida) * this.tarifa;
    }

    public boolean puedeAparcar(int planta){
        return true ;
    }

    public Vehiculo(int matricula, LocalTime horaEntrada, double tarifa) {
        // if ( matricula == 0 ){
        //     throw new IllegalArgumentException("Papu mete una matricula correcta as el favor");
        // }
        if ( horaEntrada == null){
            throw new IllegalArgumentException("Papu mete una hora entrada correcta as el favor");
        }
        this.matricula = matricula;
        this.horaEntrada = horaEntrada;
        this.tarifa = tarifa ; 
    }
    
    @Override
    public String toString() {
        // TODO Auto-generated method stub
        return "[ Matricula:"+matricula +" | Entrada: "+horaEntrada+"]";
    }

    public String getSimbolo(){
        return "[ XXX ]";
    }
    public int getMatricula() {
        return matricula;
    }
    public double getTarifa() {
        return tarifa;
    }
    public LocalTime getHoraEntrada() {
        return horaEntrada;
    }
}
