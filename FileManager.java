import java.io.*;
import java.nio.file.*;
import java.util.*;

public class FileManager {

    private static final String DATA_DIR = System.getProperty("election.data", System.getProperty("user.home") + File.separator + "election-data");
    private static final String CANDIDATE_FILE = DATA_DIR + File.separator + "candidates.txt";
    private static final String VOTER_FILE = DATA_DIR + File.separator + "voters.txt";
    private static final String VOTES_FILE = DATA_DIR + File.separator + "votes.txt";
    private static final String EXPORT_FILE = DATA_DIR + File.separator + "results_export.txt";

    static {
        try {
            Files.createDirectories(Paths.get(DATA_DIR));
            createIfNotExist(CANDIDATE_FILE);
            createIfNotExist(VOTER_FILE);
            createIfNotExist(VOTES_FILE);
        } catch (IOException e) {
            System.err.println("Error creating files: " + e.getMessage());
        }
    }

    private static void createIfNotExist(String filename) throws IOException {
        Path p = Paths.get(filename);
        if (!Files.exists(p)) Files.createFile(p);
    }

    // ------------------------------ Candidates ------------------------------

    public static List<Candidate> readCandidates() throws IOException {
        List<Candidate> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(CANDIDATE_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split("\\|");
                int id = Integer.parseInt(parts[0]);
                String name = parts[1];
                int votes = Integer.parseInt(parts[2]);
                list.add(new Candidate(id, name, votes));
            }
        }
        return list;
    }

    public static void addCandidate(String name) throws IOException {
        List<Candidate> list = readCandidates();
        int nextId = list.isEmpty() ? 1 : list.get(list.size() - 1).getId() + 1;

        Candidate c = new Candidate(nextId, name, 0);
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(CANDIDATE_FILE, true))) {
            bw.write(c.toFileString());
            bw.newLine();
        }
    }

    public static boolean deleteCandidateById(int id) throws IOException {
        List<Candidate> list = readCandidates();
        boolean found = list.removeIf(c -> c.getId() == id);

        if (found) writeAllCandidates(list);
        return found;
    }

    private static void writeAllCandidates(List<Candidate> list) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(CANDIDATE_FILE))) {
            for (Candidate c : list) {
                bw.write(c.toFileString());
                bw.newLine();
            }
        }
    }

    public static boolean incrementVote(int cid) throws IOException {
        List<Candidate> list = readCandidates();
        boolean found = false;
        for (Candidate c : list) {
            if (c.getId() == cid) {
                c.setVotes(c.getVotes() + 1);
                found = true;
                break;
            }
        }
        if (found) writeAllCandidates(list);
        return found;
    }

    public static List<Candidate> searchCandidatesByName(String term) throws IOException {
        List<Candidate> all = readCandidates();
        List<Candidate> result = new ArrayList<>();

        String t = term.toLowerCase();
        for (Candidate c : all) {
            if (c.getName().toLowerCase().contains(t)) {
                result.add(c);
            }
        }
        return result;
    }

    public static boolean editCandidateById(int id, String newName) throws IOException {
        List<Candidate> list = readCandidates();
        boolean ok = false;
        for (Candidate c : list) {
            if (c.getId() == id) {
                c.setName(newName);
                ok = true;
                break;
            }
        }
        if (ok) writeAllCandidates(list);
        return ok;
    }

    public static void exportResults() throws IOException {
        List<Candidate> list = readCandidates();

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(EXPORT_FILE))) {
            bw.write("Election Results");
            bw.newLine();
            bw.write("================");
            bw.newLine();
            for (Candidate c : list) {
                bw.write(c.getName() + " = " + c.getVotes() + " votes");
                bw.newLine();
            }
        }
    }

    // ------------------------------ Voters ------------------------------

    public static boolean registerVoter(String vid, String name, String pin) throws IOException {
        if (isVoterExists(vid)) return false;

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(VOTER_FILE, true))) {
            bw.write(vid + "|" + name + "|" + pin + "|false");
            bw.newLine();
        }
        return true;
    }

    public static boolean isVoterExists(String vid) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(VOTER_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] p = line.split("\\|");
                if (p[0].equals(vid)) return true;
            }
        }
        return false;
    }

    public static boolean validateVoterPin(String vid, String pin) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(VOTER_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split("\\|");
                if (p[0].equals(vid)) {
                    return p[2].equals(pin);
                }
            }
        }
        return false;
    }

    public static boolean hasVoted(String vid) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(VOTER_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split("\\|");
                if (p[0].equals(vid)) {
                    return Boolean.parseBoolean(p[3]);
                }
            }
        }
        return false;
    }

    public static void markVoted(String vid) throws IOException {
        List<String> lines = Files.readAllLines(Paths.get(VOTER_FILE));

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(VOTER_FILE))) {
            for (String line : lines) {
                if (line.trim().isEmpty()) { bw.newLine(); continue; }

                String[] p = line.split("\\|");

                if (p[0].equals(vid)) {
                    bw.write(p[0] + "|" + p[1] + "|" + p[2] + "|true");
                } else {
                    bw.write(line);
                }
                bw.newLine();
            }
        }
    }

    public static void recordVote(String vid, int cid, String ts) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(VOTES_FILE, true))) {
            bw.write(vid + "|" + cid + "|" + ts);
            bw.newLine();
        }
    }

    public static String generateVoterId() throws IOException {
        int count = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(VOTER_FILE))) {
            while (br.readLine() != null) count++;
        }
        return String.format("V%03d", count + 1);
    }
}