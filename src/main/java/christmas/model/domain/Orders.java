package christmas.model.domain;

import christmas.model.domain.menu.Appetizer;
import christmas.model.domain.menu.Desert;
import christmas.model.domain.menu.Drink;
import christmas.model.domain.menu.Main;

import java.util.Set;

public class Orders {
    private final static Integer CRITERION_PRICE = 120_000;

    private final Set<Appetizer> appetizers;
    private final Set<Desert> deserts;
    private final Set<Drink> drinks;
    private final Set<Main> mains;

    private Orders(Set<Appetizer> appetizers, Set<Desert> deserts, Set<Drink> drinks, Set<Main> mains) {
        this.appetizers = appetizers;
        this.deserts = deserts;
        this.drinks = drinks;
        this.mains = mains;
    }

    public static Orders of(Set<Appetizer> appetizers, Set<Desert> deserts, Set<Drink> drinks, Set<Main> mains) {
        return new Orders(appetizers, deserts, drinks, mains);
    }

    public int calculateMenuPriceBefore() {
        int appetizersPrice = appetizers.stream().mapToInt(Appetizer::getPrice).sum();
        int desertsPrice = deserts.stream().mapToInt(Desert::getPrice).sum();
        int drinksPrice = drinks.stream().mapToInt(Drink::getPrice).sum();
        int mainPrice = mains.stream().mapToInt(Main::getPrice).sum();

        return appetizersPrice + desertsPrice + drinksPrice + mainPrice;
    }

    public static boolean isOverPrice(int price) {
        return price >= CRITERION_PRICE;
    }
}
