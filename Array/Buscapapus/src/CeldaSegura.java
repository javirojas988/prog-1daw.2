public class CeldaSegura extends Celda {
    
    @Override
    public String toString() {
        if ( isOculta() ){
            return super.toString();
        }
        return ""+getMinasColindantes();
    }

}
