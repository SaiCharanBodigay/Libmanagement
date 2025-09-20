package library.members;

public class Member {
    protected int memberId;
    protected String name;
    protected String type; // "Student" or "Faculty"

    public Member(int memberId, String name, String type) {
        this.memberId = memberId;
        this.name = name;
        this.type = type;
    }

    public int getMemberId() { return memberId; }
    public String getName() { return name; }
    public String getType() { return type; }

    // Convert to CSV
    public String toCSV() {
        return memberId + "," + name + "," + type;
    }

    // Create Member from CSV
    public static Member fromCSV(String line) {
        String[] parts = line.split(",");
        if (parts.length < 3) return null;
        int id = Integer.parseInt(parts[0]);
        String name = parts[1];
        String type = parts[2];
        return new Member(id, name, type);
    }

    @Override
    public String toString() {
        return memberId + " - " + name + " (" + type + ")";
    }
}

