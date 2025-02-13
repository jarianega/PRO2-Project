package ex2;

import java.util.ArrayList;
import java.util.List;

public class Test {
    public static void main(String[] args) {
        Item food = new Food(10, "food");
        Item elApp = new ElApp(10, "elApp");
        Item alcoBev = new AlcoBevAdapter(10, "alcoBev");

        ArrayList<Item> items = new ArrayList<>(List.of(food, elApp, alcoBev));

        for(Item item : items){
            System.out.println(item.calcVAT() + " kr");
        }
    }
}
