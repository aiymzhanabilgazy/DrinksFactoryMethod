package Factory;

public class JuiceFactory implements IDrinksFactory {
    @Override
    public Drinks createDrinks() {
        return new Juice();
    }
}
