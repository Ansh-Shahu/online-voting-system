import java.io.Console;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.io.IOException;

public class ElectionSystem {

    private Scanner sc = new Scanner(System.in);
    private Admin admin = new Admin("Administrator");

    public void start() {
        System.out.println();
        System.out.println("=========================================");
        System.out.println("          ELECTION / VOTING SYSTEM");
        System.out.println("=========================================");
        System.out.println();
        mainMenuLoop();
    }

    private void mainMenuLoop() {
        while (true) {
            System.out.println();
            System.out.println("                 MAIN MENU");
            System.out.println("-------------------------------------------------");
            System.out.println("1. Admin Login");
            System.out.println("2. Voter (Register / Login)");
            System.out.println("3. Exit");
            System.out.println("-------------------------------------------------");
            System.out.print("Enter choice: ");

            try {
                int ch = Integer.parseInt(sc.nextLine().trim());
                switch (ch) {
                    case 1 -> adminLogin();
                    case 2 -> voterGateway();
                    case 3 -> { System.out.println("Exiting... Goodbye!"); return; }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    // ---------------- Admin Login ----------------
    private void adminLogin() {
        System.out.println();
        System.out.print("Enter admin username: ");
        String u = sc.nextLine().trim();

        Console console = System.console();
        String p;

        if (console != null) {
            char[] pwd = console.readPassword("Enter admin password: ");
            p = new String(pwd);
        } else {
            System.out.print("Enter admin password: ");
            p = sc.nextLine().trim();
        }

        if (admin.login(u, p)) {
            System.out.println("Admin logged in successfully.");
            adminLoop();
        } else {
            System.out.println("Invalid credentials.");
        }
    }

    // ---------------- Admin Menu Loop ----------------
    private void adminLoop() {
        while (true) {
            admin.displayMenu();

            try {
                int ch = Integer.parseInt(sc.nextLine().trim());
                switch (ch) {
                    case 1 -> addCandidateFlow();
                    case 2 -> viewCandidatesFlow();
                    case 3 -> deleteCandidateFlow();
                    case 4 -> admin.viewResults();
                    case 5 -> searchCandidateFlow();
                    case 6 -> editCandidateFlow();
                    case 7 -> exportResultsFlow();
                    case 8 -> clearScreen();
                    case 9 -> {
                        System.out.println("Admin logged out at " +
                                LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
                        return;
                    }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void addCandidateFlow() throws IOException {
        System.out.print("Enter candidate name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }

        FileManager.addCandidate(name);
        System.out.println("Candidate added successfully.");
    }

    private void viewCandidatesFlow() throws IOException {
        List<Candidate> list = FileManager.readCandidates();

        if (list.isEmpty()) {
            System.out.println("No candidates found.");
            return;
        }

        System.out.println();
        for (Candidate c : list) c.showDetails();
        System.out.println();
    }

    private void deleteCandidateFlow() throws IOException {
        viewCandidatesFlow();
        System.out.print("Enter candidate ID to delete: ");

        try {
            int id = Integer.parseInt(sc.nextLine().trim());
            boolean ok = FileManager.deleteCandidateById(id);

            System.out.println(ok ? "Candidate deleted." : "Candidate not found.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID.");
        }
    }

    private void searchCandidateFlow() throws IOException {
        System.out.print("Enter name to search: ");
        String term = sc.nextLine().trim();

        List<Candidate> found = FileManager.searchCandidatesByName(term);

        if (found.isEmpty()) {
            System.out.println("No matching candidates found.");
            return;
        }

        System.out.println();
        for (Candidate c : found) c.showDetails();
        System.out.println();
    }

    private void editCandidateFlow() throws IOException {
        viewCandidatesFlow();
        System.out.print("Enter candidate ID to edit: ");

        try {
            int id = Integer.parseInt(sc.nextLine().trim());

            System.out.print("Enter new name: ");
            String newName = sc.nextLine().trim();

            if (newName.isEmpty()) {
                System.out.println("Name cannot be empty.");
                return;
            }

            boolean ok = FileManager.editCandidateById(id, newName);

            System.out.println(ok ? "Candidate updated." : "Candidate not found.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number.");
        }
    }

    private void exportResultsFlow() throws IOException {
        FileManager.exportResults();
        System.out.println("Results exported to results_export.txt");
    }

    // ---------------- Voter Gateway ----------------
    private void voterGateway() {
        while (true) {
            System.out.println();
            System.out.println("-------------- VOTER GATEWAY --------------");
            System.out.println("1. Register as Voter");
            System.out.println("2. Login");
            System.out.println("3. Back");
            System.out.println("-------------------------------------------");
            System.out.print("Enter choice: ");

            try {
                int ch = Integer.parseInt(sc.nextLine().trim());
                switch (ch) {
                    case 1 -> registerVoterFlow();
                    case 2 -> voterLoginFlow();
                    case 3 -> { return; }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number.");
            } catch (IOException ioe) {
                System.out.println("File error: " + ioe.getMessage());
            }
        }
    }

    private void registerVoterFlow() throws IOException {
        System.out.print("Enter your full name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }

        String pin;
        while (true) {
            System.out.print("Set 4-digit PIN: ");
            pin = sc.nextLine().trim();
            if (pin.matches("\\d{4}")) break;
            System.out.println("PIN must be exactly 4 digits.");
        }

        String newId = FileManager.generateVoterId();
        boolean ok = FileManager.registerVoter(newId, name, pin);

        System.out.println(ok
                ? "Registered successfully! Your Voter ID: " + newId
                : "Registration failed.");
    }

    private void voterLoginFlow() {
        System.out.print("Enter Voter ID: ");
        String vid = sc.nextLine().trim();

        try {
            if (!FileManager.isVoterExists(vid)) {
                System.out.println("Voter not found.");
                return;
            }

            Console console = System.console();
            String pin;

            if (console != null) {
                char[] p = console.readPassword("Enter PIN: ");
                pin = new String(p);
            } else {
                System.out.print("Enter PIN: ");
                pin = sc.nextLine().trim();
            }

            if (!FileManager.validateVoterPin(vid, pin)) {
                System.out.println("Wrong PIN.");
                return;
            }

            Voter voter = new Voter("Voter", vid);
            voterLoop(voter);

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }

    // ---------------- Voter Loop ----------------
    private void voterLoop(Voter voter) {
        while (true) {
            voter.displayMenu();

            try {
                int ch = Integer.parseInt(sc.nextLine().trim());
                switch (ch) {
                    case 1 -> castVoteFlow(voter);
                    case 2 -> viewCandidatesFlow();
                    case 3 -> clearScreen();
                    case 4 -> { System.out.println("Logged out."); return; }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void castVoteFlow(Voter voter) {
        try {
            String vid = voter.getVoterId();

            if (FileManager.hasVoted(vid)) {
                throw new AlreadyVotedException("You have already voted.");
            }

            List<Candidate> list = FileManager.readCandidates();

            if (list.isEmpty()) {
                System.out.println("No candidates available.");
                return;
            }

            System.out.println();
            System.out.println("Candidates:");
            for (Candidate c : list) c.showDetails();
            System.out.println();

            System.out.print("Enter candidate ID: ");
            int cid = Integer.parseInt(sc.nextLine().trim());

            // Confirm PIN again
            Console console = System.console();
            String pinConfirm;

            if (console != null) {
                char[] p = console.readPassword("Re-enter PIN to confirm vote: ");
                pinConfirm = new String(p);
            } else {
                System.out.print("Re-enter PIN to confirm vote: ");
                pinConfirm = sc.nextLine().trim();
            }

            if (!FileManager.validateVoterPin(vid, pinConfirm)) {
                System.out.println("PIN mismatch. Vote cancelled.");
                return;
            }

            boolean ok = FileManager.incrementVote(cid);

            if (!ok) {
                System.out.println("Candidate not found.");
                return;
            }

            String ts = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            FileManager.recordVote(vid, cid, ts);
            FileManager.markVoted(vid);

            System.out.println("Vote recorded. Thank you!");

        } catch (AlreadyVotedException ave) {
            System.out.println("Error: " + ave.getMessage());
        } catch (Exception e) {
            System.out.println("Invalid input.");
        }
    }


    // ---------------- Utility ----------------
    private void clearScreen() {
        try {
            if (System.getProperty("os.name").toLowerCase().contains("win")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                for (int i = 0; i < 50; i++) System.out.println();
            }
        } catch (Exception e) {
            for (int i = 0; i < 50; i++) System.out.println();
        }
    }
}