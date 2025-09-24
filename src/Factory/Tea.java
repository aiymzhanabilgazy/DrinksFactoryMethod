package Factory;

public class Tea  implements Drinks {
    @Override
    public void make() {
        System.out.println("Preparing a tea");
    }
}
