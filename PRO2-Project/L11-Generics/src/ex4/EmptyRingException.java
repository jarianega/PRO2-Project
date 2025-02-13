package ex4;

public class EmptyRingException extends RuntimeException {
    public EmptyRingException(){
        super("The ring is empty");
    }
}
