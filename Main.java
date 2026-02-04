package votingSystemProject;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        CandidateService service = new CandidateService();
        int choice;

        do {
            System.out.println("\n===== VOTING SYSTEM =====");
            System.out.println("1. Add Candidate");
            System.out.println("2. View Candidates");
            System.out.println("3. Cast Vote");
            System.out.println("4. View Results");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter candidate name: ");
                    service.addCandidate(sc.nextLine());
                    break;

                case 2:
                    service.viewCandidates();
                    break;

                case 3:
                    System.out.print("Enter candidate ID: ");
                    service.castVote(sc.nextInt());
                    break;

                case 4:
                    service.viewResults();
                    break;

                case 5:
                    System.out.println("Election completed successfully...\nExiting 👋...");
                    break;

                default:
                    System.out.println("❌ Invalid choice");
            }

        } while (choice != 5);

        sc.close();

	}

}
