public class Celda {
    private boolean oculta = true ;
    private boolean bandera = false;
    private int minasColindantes = 0 ; 

    public Celda(){
    }

    public boolean esMina(){
        return false ;
    }
    public void sumarse(){
        this.minasColindantes++;
    }
    public void descrubirse(){
        if ( !bandera && oculta) {
            oculta = false;
        }
    }

    public void togleBandera(){
        if ( this.bandera){
            this.bandera = false;
        } else {
            this.bandera = true;
        }
    }
    
    public boolean isOculta() {
        return oculta;
    }
    public void setOculta(boolean oculta) {
        this.oculta = oculta;
    }
    public boolean isBandera() {
        return bandera;
    }
    public int getMinasColindantes() {
        return minasColindantes;
    }
    @Override
    public String toString() {
        if ( oculta ){
            if( bandera){
                return "F";
            } else {
                return "■";
            }
        }else {
            return " "; // hja decide
        }
        
    }
}
