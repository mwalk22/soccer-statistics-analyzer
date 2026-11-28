import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n=== Soccer Statistics Analyzer ===");
            System.out.println("1. Add player");
            System.out.println("2. View all players");
            System.out.println("3. Search players");
            System.out.println("4. Compare players");
            System.out.println("5. Rank players");
            System.out.println("6. Exit");
            System.out.print("Select an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.println("Add player feature coming soon.");
                    break;
                case "2":
                    System.out.println("View players feature coming soon.");
                    break;
                case "3":
                    System.out.println("Search feature coming soon.");
                    break;
                case "4":
                    System.out.println("Comparison feature coming soon.");
                    break;
                case "5":
                    System.out.println("Ranking feature coming soon.");
                    break;
                case "6":
                    running = false;
                    System.out.println("Exiting Soccer Statistics Analyzer.");
                    break;
                default:
                    System.out.println("Invalid option. Please select 1-6.");
            }
        }

        scanner.close();
    }
}
