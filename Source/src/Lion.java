public class Lion extends Animal {

    public Lion() {
        super("Lion");
        System.out.println("LION inherits Animal");
    }

    public Lion(String name) {
        super(name);
        System.out.println("LION inherits Animal");
    }

    public void display() {
        System.out.println("Lion Display");
    }

    @Override
    public void sound() {
        System.out.println("Sound: Roar");
    }

    @Override
    public void food() {
        System.out.println("Food: Meat");
    }

    public void displayAll() {
        display();
        numOfEyes();
        numOfLimbs();
        sound();
        food();
    }
}