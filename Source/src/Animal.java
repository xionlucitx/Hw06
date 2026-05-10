public abstract class Animal {

    String animalName;

    Animal(){
        System.out.println("This is an Animal, an abstract class");
    }

    public Animal(String animalName) {
        this.animalName = animalName;
        System.out.println("This is Animal, an abstract class. Current animal: " + this.animalName);
    }

    public void numOfEyes() {
        if (animalName != null) {
            System.out.println(animalName + " has 2 eyes");
        } else {
            System.out.println("Number of eyes: 2");
        }
    }

    public void numOfLimbs() {
        if (animalName != null) {
            System.out.println(animalName + " has 4 limbs");
        } else {
            System.out.println("Number of limbs: 4");
        }
    }

    public abstract void sound();
    public abstract void food();
}