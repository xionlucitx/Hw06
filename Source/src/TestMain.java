class TestMain {

    public static void main(String[] args) {

        Utility utility = new Utility();

        // Lion
        String lionName = utility.checkForName("Lion");
        Lion lionObj = utility.getLionObject(lionName);
        lionObj.displayAll();
        System.out.println("--------------------\n");

        // Giraffe
        String giraffeName = utility.checkForName("Giraffe");
        Giraffe giraffeObj = utility.getGiraffeObject(giraffeName);
        giraffeObj.displayAll();
        System.out.println("--------------------\n");

        // Bear
        String bearName = utility.checkForName("Bear");
        Bear bearObj = utility.getBearObject(bearName);
        bearObj.displayAll();
        System.out.println("--------------------\n");
    }
}