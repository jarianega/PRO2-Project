package opg2;

public class Test {
    public static void main(String[] args) {
        ObservableBag bag = new ObservableBag();
        Observer observer = new Observer();

        bag.registerObserver(observer);

        bag.add("item1");
        bag.add("item2");
        bag.add("item3");
        bag.add("item1");
        bag.remove("item1");

        bag.forEach(item -> System.out.println(item));
    }
}
