import java.time.LocalTime;

public class Furgo extends Vehiculo{

    public Furgo(int matricula, LocalTime horaEntrada) {
        super(matricula, horaEntrada, 0.08);
        //TODO Auto-generated constructor stub
    }

   
    @Override
    public boolean puedeAparcar(int planta) {
        if  ( planta == 0 ){
            return true ; 
        } else {
            return  false;
        }
        
    }
    @Override
    public String toString() {
        // TODO Auto-generated method stub
        return  "Furgoneta ->"+ super.toString() + "(0,08 €/min)";
    }

    @Override
    public String getSimbolo() {
        // TODO Auto-generated method stub
        return "[ f ]";
    }
}
