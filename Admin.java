import java.util.List;

public class Admin extends User {

    private final String username = "admin";
    private final String password = "admin123";

    public Admin(String name) {
        super(name);
    }

    public boolean login(String user, String pass) {
        return username.equals(user) && password.equals(pass);
    }

    @Override
    public void displayMenu() {
        super.superMessage();

        System.out.println("--------------- ADMIN MENU ---------------");
        System.out.println("Welcome, Administrator!");
        System.out.println();
        System.out.println("1. Add Candidate");
        System.out.println("2. View Candidates");
        System.out.println("3. Delete Candidate");
        System.out.println("4. View Results");
        System.out.println("5. Search Candidate");
        System.out.println("6. Edit Candidate");
        System.out.println("7. Export Results");
        System.out.println("8. Clear Screen");
        System.out.println("9. Logout");
        System.out.println("------------------------------------------");
        System.out.print("Enter choice: ");
    }

    // Required for "case 4"
    public void viewResults() throws Exception {
        List<Candidate> list = FileManager.readCandidates();
        System.out.println();
        System.out.println("Results:");
        System.out.println("ID\tName\tVotes");
        for (Candidate c : list) {
            System.out.printf("%d\t%s\t%d%n", c.getId(), c.getName(), c.getVotes());
        }
        System.out.println();
    }
}