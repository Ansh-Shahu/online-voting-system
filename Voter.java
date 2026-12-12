public class Voter extends User {

    private String voterId;

    public Voter(String name, String voterId) {
        super(name);
        this.voterId = voterId;
    }

    public String getVoterId() {
        return voterId;
    }

    @Override
    public void displayMenu() {
        super.superMessage();

        System.out.println("---------------- VOTER MENU ----------------");
        System.out.println("Welcome, dear voter!");
        System.out.println();
        System.out.println("1. Cast Vote");
        System.out.println("2. View Candidates");
        System.out.println("3. Clear Screen");
        System.out.println("4. Logout");
        System.out.println("--------------------------------------------");
        System.out.print("Enter choice: ");
    }
}