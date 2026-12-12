public abstract class User {
    protected String name;

    public User(String name) {
        this.name = name;
    }

    public void superMessage() {
        System.out.println();
        System.out.println("=========================================");
        System.out.println("          ELECTION / VOTING SYSTEM");
        System.out.println("=========================================");
        System.out.println();
    }

    public abstract void displayMenu();
}