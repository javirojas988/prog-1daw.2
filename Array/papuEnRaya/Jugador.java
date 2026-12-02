public class Jugador {
    private String ficha ; 
    private String nombre;
    
    public Jugador ( String ficha, String nombre){
        this.ficha = ficha;
        this.nombre = nombre;
    }
    public String getNombre() {
        return nombre;
    }
    @Override
    public String toString() {
        return ficha;
    }

}
