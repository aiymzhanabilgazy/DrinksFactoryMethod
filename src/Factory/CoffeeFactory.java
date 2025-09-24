package Factory;

public class CoffeeFactory implements IDrinksFactory {
    @Override
    public Drinks createDrinks(){
        return new Coffee();
    }
}
