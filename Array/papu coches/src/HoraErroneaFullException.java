public class HoraErroneaFullException extends RuntimeException {
    public HoraErroneaFullException(){
        super("Error con la hora introducida, introduce una hora posterior a la que tenemos");
    }
}
