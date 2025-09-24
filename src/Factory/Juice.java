package Factory;

public class Juice implements Drinks {
    @Override
    public void make(){
        System.out.println("Preparing a juice");
    }
}
