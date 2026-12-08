public class CeldaMina  extends  Celda{

    // claude, honestidad
    @Override 
    public boolean esMina(){
        return true;
    }

    @Override
    public String toString() {
        if ( isOculta() ){
            return super.toString();
        }
        return "*";
    }
}
