import java.util.*;

public class StudentVotingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] candidates = {"Alice", "Bob", "Charlie"};
        int[] votes = new int[candidates.length];
        HashSet<String> votedStudents = new HashSet<>();

        System.out.println("=== 🗳 Student Voting System ===");
        System.out.print("Enter number of students allowed to vote: ");
        int totalStudents = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < totalStudents; i++) {
            System.out.println("\nStudent " + (i + 1) + ", please enter your Student ID: ");
            String id = sc.nextLine();

            if (votedStudents.contains(id)) {
                System.out.println("❌ You have already voted! You cannot vote twice.");
                i--;
                continue;
            }

            System.out.println("Candidates:");
            for (int j = 0; j < candidates.length; j++) {
                System.out.println((j + 1) + ". " + candidates[j]);
            }

            System.out.print("Enter your choice (1-" + candidates.length + "): ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice >= 1 && choice <= candidates.length) {
                votes[choice - 1]++;
                votedStudents.add(id);
                System.out.println("✅ Vote recorded successfully for " + candidates[choice - 1]);
            } else {
                System.out.println("⚠ Invalid choice! Try again.");
                i--;
            }
        }

        System.out.println("\n=== 📊 Voting Results ===");
        int maxVotes = 0;
        String winner = "";

        for (int i = 0; i < candidates.length; i++) {
            System.out.println(candidates[i] + " received " + votes[i] + " votes.");
            if (votes[i] > maxVotes) {
                maxVotes = votes[i];
                winner = candidates[i];
            }
        }

        int tieCount = 0;
        for (int v : votes) {
            if (v == maxVotes) tieCount++;
        }

        System.out.println("\n==============================");
        if (tieCount > 1) {
            System.out.println("🤝 It's a tie between multiple candidates!");
        } else {
            System.out.println("🏆 The winner is: " + winner + " with " + maxVotes + " votes!");
        }
        System.out.println("==============================");

        sc.close();
    }
}