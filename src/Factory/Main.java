package Factory;
public class Main {
    public static void main(String[] args) {
        IDrinksFactory teaFactory = new TeaFactory();
        Drinks tea = teaFactory.createDrinks();
        tea.make();

        IDrinksFactory coffeeFactory = new CoffeeFactory();
        Drinks coffee = coffeeFactory.createDrinks();
        coffee.make();

        IDrinksFactory juiceFactory = new JuiceFactory();
        Drinks juice = juiceFactory.createDrinks();
        juice.make();
    }
}