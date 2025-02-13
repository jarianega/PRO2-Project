package ex2Singleton;

public class Counter {
    private static Counter uniqueInstance;
    private int value;

    private Counter(){
        value = 0;
    }

    // Lazy initialisation
    // alternativt: private final static Counter uniqueInstance = new Counter(); og public static Counter getInstance(){ return uniqueInstance; }
    public static Counter getInstance(){
        if(uniqueInstance == null){
            uniqueInstance = new Counter();
        }
        return uniqueInstance;
    }

    public void count(){
        value ++;
    }

    public void times(){
        value = 2 * value;
    }

    public void zero(){
        value = 0;
    }

    public int getValue() {
        return value;
    }
}
