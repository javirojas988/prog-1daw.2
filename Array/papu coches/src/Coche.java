import java.time.LocalTime;

public class Coche extends Vehiculo{

    

    
    public Coche(int matricula, LocalTime horaEntrada) {
        super(matricula, horaEntrada, 0.05);
        //TODO Auto-generated constructor stub
    }

    @Override
    public String toString() {
        
        return  "Coche ->"+ super.toString() + "(0,05 €/min)";
    }

    @Override
    public String getSimbolo() {
        // TODO Auto-generated method stub
        return "[ c ]";
    }
}
