package Factory;

public class TeaFactory implements IDrinksFactory{
    @Override
    public Drinks createDrinks() {
        return new Tea();
    }
}
