import java.util.*;

class Member {
    private int memberId;
    private String name;
    private int age;
    private String sport;

    public Member(int memberId, String name, int age) {
        this.memberId = memberId;
        this.name = name;
        this.age = age;
        this.sport = "Not Assigned";
    }

    public int getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getSport() {
        return sport;
    }

    public void assignSport(String sport) {
        this.sport = sport;
    }

    public void displayInfo() {
        System.out.println("ID: " + memberId + " | Name: " + name + " | Age: " + age + " | Sport: " + sport);
    }

    private List<Match> matches = new ArrayList<>();

    public void addMatch(Match match) {
        matches.add(match);
    }

    public void displayMatchHistory() {
        if (matches.isEmpty()) {
            System.out.println("No match history for " + name);
            return;
        }
        System.out.println("Match History for " + name + ":");
        for (Match m : matches) {
            m.display();
        }
    }

    public String getStats() {
        int total = matches.size();
        int wins = 0, losses = 0, draws = 0;
        for (Match m : matches) {
            String res = m.getResult().toLowerCase();
            if (res.equals("win")) wins++;
            else if (res.equals("loss")) losses++;
            else if (res.equals("draw")) draws++;
        }
        return "Total Matches: " + total + " | Wins: " + wins + " | Losses: " + losses + " | Draws: " + draws;
    }
}

class Match {
    private String opponent;
    private int score;
    private String date;
    private String result;

    public Match(String opponent, int score, String date, String result) {
        this.opponent = opponent;
        this.score = score;
        this.date = date;
        this.result = result;
    }

    public String getOpponent() {
        return opponent;
    }

    public int getScore() {
        return score;
    }

    public String getDate() {
        return date;
    }

    public String getResult() {
        return result;
    }

    public void display() {
        System.out.println("Opponent: " + opponent + " | Score: " + score + " | Date: " + date + " | Result: " + result);
    }
}

public class SportsClubManagement {
    private static Scanner sc = new Scanner(System.in);
    private static List<Member> members = new ArrayList<>();
    private static List<String> sports = new ArrayList<>();
    private static int memberCounter = 1;

    public static void main(String[] args) {
        // Preloaded sports
        sports.add("Cricket");
        sports.add("Football");
        sports.add("Badminton");
        sports.add("Basketball");
        sports.add("Tennis");
        sports.add("Volleyball");
        sports.add("Hockey");

        int choice;
        do {
            System.out.println("\n=== SPORTS CLUB MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Member");
            System.out.println("2. View Members");
            System.out.println("3. Search Member");
            System.out.println("4. Remove Member");
            System.out.println("5. View Sports");
            System.out.println("6. Assign Sport to Member");
            System.out.println("7. Add Match Result");
            System.out.println("8. View Match History");
            System.out.println("9. View Player Stats");
            System.out.println("10. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> addMember();
                case 2 -> viewMembers();
                case 3 -> searchMember();
                case 4 -> removeMember();
                case 5 -> viewSports();
                case 6 -> assignSport();
                case 7 -> addMatchResult();
                case 8 -> viewMatchHistory();
                case 9 -> viewPlayerStats();
                case 10 -> System.out.println("Exiting... Thank you!");
                default -> System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 10);
    }

    private static void addMember() {
        System.out.print("Enter Member Name: ");
        sc.nextLine(); 
        String name = sc.nextLine();
        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        Member member = new Member(memberCounter++, name, age);
        members.add(member);
        System.out.println(" Member added successfully!");
    }

    private static void viewMembers() {
        if (members.isEmpty()) {
            System.out.println("No members found!");
            return;
        }
        System.out.println("\n--- Member List ---");
        for (Member m : members) {
            m.displayInfo();
        }
    }

    private static void searchMember() {
        System.out.print("Enter Member ID to search: ");
        int id = sc.nextInt();
        for (Member m : members) {
            if (m.getMemberId() == id) {
                m.displayInfo();
                return;
            }
        }
        System.out.println(" Member not found!");
    }

    private static void removeMember() {
        System.out.print("Enter Member ID to remove: ");
        int id = sc.nextInt();
        Iterator<Member> it = members.iterator();
        while (it.hasNext()) {
            Member m = it.next();
            if (m.getMemberId() == id) {
                it.remove();
                System.out.println(" Member removed successfully!");
                return;
            }
        }
        System.out.println(" Member not found!");
    }

    private static void viewSports() {
        System.out.println("\n--- Available Sports ---");
        for (int i = 0; i < sports.size(); i++) {
            System.out.println((i + 1) + ". " + sports.get(i));
        }
    }

    private static void assignSport() {
        if (members.isEmpty()) {
            System.out.println("No members available!");
            return;
        }

        System.out.print("Enter Member ID: ");
        int id = sc.nextInt();
        Member selectedMember = null;

        for (Member m : members) {
            if (m.getMemberId() == id) {
                selectedMember = m;
                break;
            }
        }

        if (selectedMember == null) {
            System.out.println(" Member not found!");
            return;
        }

        viewSports();
        System.out.print("Choose a sport number: ");
        int sportChoice = sc.nextInt();

        if (sportChoice < 1 || sportChoice > sports.size()) {
            System.out.println(" Invalid sport choice!");
            return;
        }

        selectedMember.assignSport(sports.get(sportChoice - 1));
        System.out.println(" Sport assigned successfully!");
    }

    private static void addMatchResult() {
        if (members.isEmpty()) {
            System.out.println("No members available!");
            return;
        }

        System.out.print("Enter Member ID: ");
        int id = sc.nextInt();
        Member selectedMember = null;

        for (Member m : members) {
            if (m.getMemberId() == id) {
                selectedMember = m;
                break;
            }
        }

        if (selectedMember == null) {
            System.out.println(" Member not found!");
            return;
        }

        System.out.print("Enter Opponent: ");
        sc.nextLine();
        String opponent = sc.nextLine();
        System.out.print("Enter Score: ");
        int score = sc.nextInt();
        System.out.print("Enter Date (YYYY-MM-DD): ");
        sc.nextLine();
        String date = sc.nextLine();
        System.out.print("Enter Result (Win/Loss/Draw): ");
        String result = sc.nextLine();

        Match match = new Match(opponent, score, date, result);
        selectedMember.addMatch(match);
        System.out.println(" Match result added successfully!");
    }

    private static void viewMatchHistory() {
        if (members.isEmpty()) {
            System.out.println("No members available!");
            return;
        }

        System.out.print("Enter Member ID: ");
        int id = sc.nextInt();
        for (Member m : members) {
            if (m.getMemberId() == id) {
                m.displayMatchHistory();
                return;
            }
        }
        System.out.println(" Member not found!");
    }

    private static void viewPlayerStats() {
        if (members.isEmpty()) {
            System.out.println("No members available!");
            return;
        }

        System.out.print("Enter Member ID: ");
        int id = sc.nextInt();
        for (Member m : members) {
            if (m.getMemberId() == id) {
                System.out.println("Stats for " + m.getName() + ":");
                System.out.println(m.getStats());
                return;
            }
        }
        System.out.println(" Member not found!");
    }
}
