import java.time.LocalTime;

public class Moto extends Vehiculo {

    public Moto(int matricula, LocalTime horaEntrada) {
        super(matricula, horaEntrada, 0.03);
        //TODO Auto-generated constructor stub
    }
    @Override
    public String toString() {
        // TODO Auto-generated method stub
        return  "Moto ->"+ super.toString() + "(0,03 €/min)";
    }

    @Override
    public String getSimbolo() {
        // TODO Auto-generated method stub
        return "[ m ]";
    }
}
