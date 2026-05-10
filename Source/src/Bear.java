public class Bear extends Animal {

    public Bear() {
        super("Bear");
        System.out.println("BEAR inherits Animal");
    }

    public Bear(String name) {
        super(name);
        System.out.println("BEAR inherits Animal");
    }

    public void display() {
        System.out.println("Bear Display");
    }

    @Override
    public void sound() {
        System.out.println("Sound: Growl");
    }

    @Override
    public void food() {
        System.out.println("Food: Meat and Plant based");
    }

    public void displayAll() {
        display();
        numOfEyes();
        numOfLimbs();
        sound();
        food();
    }
}