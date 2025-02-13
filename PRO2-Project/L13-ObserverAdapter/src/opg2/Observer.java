package opg2;

public class Observer implements BagObserver {
    @Override
    public void update(String element, int count) {
        System.out.println(element + " was added to bag - count: " + count);
    }
}
