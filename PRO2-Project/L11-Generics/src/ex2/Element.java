package ex2;

public class Element implements Comparable<Element> {
    private int number;

    public Element(int number){
        this.number = number;
    }

    @Override
    public String toString() {
        return number + "";
    }

    @Override
    public int compareTo(Element o) {
        return number - o.number;
    }
}
