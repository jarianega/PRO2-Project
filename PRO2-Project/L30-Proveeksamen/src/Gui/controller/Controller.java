package Gui.controller;

import Gui.model.Pizza;
import Gui.storage.Storage;

public class Controller {
    public static Pizza createPizza(String name, double price){
        Pizza pizza = new Pizza(name, price);
        Storage.addPizza(pizza);
        return pizza;
    }

    // get pizzas som skulle kaldes i gui
}
