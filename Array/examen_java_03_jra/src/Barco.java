public class Barco {
    private String nombre;
    private int tamanio;
    private int impactos = 0;
    private boolean hundido = false ;

    public int getTamanio() {
        return tamanio;
    }

    public void setImpactos(int impactos) {
        this.impactos = impactos;
    }
    public int getImpactos() {
        return impactos;
    }

    public String estado() {
        if (tamanio < impactos) {
            return "a flote";
        } else
            return "hundido";
    }
    public void chequearEstado(){
        if (tamanio >= impactos) {
            hundido = true ; 
        }
    }
    public boolean isHundido() {
        return hundido;
    }
    public Barco(String nombre, int tamanio) {
        this.nombre = nombre;
        this.tamanio = tamanio;
        
    }

    @Override
    public String toString() {
        return nombre + " [ impactos: " + impactos + " / " + tamanio + " - " + estado();
    }
}
