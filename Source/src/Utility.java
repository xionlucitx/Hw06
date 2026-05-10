import java.util.Scanner;

public class Utility {

    Scanner scanner = new Scanner(System.in);

    public String checkForName(String animalType) {
        System.out.print("Do you have a name for the " + animalType + "? (yes/no): ");
        String answer = scanner.nextLine().trim().toLowerCase();

        if (answer.equals("yes")) {
            System.out.print("Enter the name for the " + animalType + ": ");
            return scanner.nextLine().trim();
        }

        return null;
    }

    public Lion getLionObject(String lionName) {
        if (lionName == null) {
            return new Lion();
        } else {
            return new Lion(lionName);
        }
    }

    public Giraffe getGiraffeObject(String giraffeName) {
        if (giraffeName == null) {
            return new Giraffe();
        } else {
            return new Giraffe(giraffeName);
        }
    }

    public Bear getBearObject(String bearName) {
        if (bearName == null) {
            return new Bear();
        } else {
            return new Bear(bearName);
        }
    }
}