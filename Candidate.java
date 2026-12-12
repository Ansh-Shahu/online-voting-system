public class Candidate implements Displayable {

    private int id;
    private String name;
    private int votes;
    public final int MAX_NAME_LENGTH = 30;

    public Candidate(int id, String name, int votes) {
        this.id = id;
        this.name = name.length() > MAX_NAME_LENGTH ? name.substring(0, MAX_NAME_LENGTH) : name;
        this.votes = votes;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getVotes() { return votes; }

    public void setName(String newName) {
        this.name = newName.length() > MAX_NAME_LENGTH ? newName.substring(0, MAX_NAME_LENGTH) : newName;
    }

    public void setVotes(int votes) { this.votes = votes; }

    public String toFileString() {
        return id + "|" + name + "|" + votes;
    }

    @Override
    public void showDetails() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return id + ". " + name + " (" + votes + " votes)";
    }
}