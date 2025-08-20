public class Horse extends Animal implements Hebivores{
    @Override
    public void walk() {
        System.out.println("horse walks");
    }

    @Override
    public void eat() {
        System.out.println("eats grass");
    }
}
