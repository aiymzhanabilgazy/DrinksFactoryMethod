package Factory;

public class Coffee implements Drinks {
    @Override
    public void make(){
        System.out.println("Preparing a coffee");
    }
}
