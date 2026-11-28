import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Player> players = new ArrayList<>();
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
                    addPlayer(scanner, players);
                    break;
                case "2":
                    displayPlayers(players);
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

    private static void addPlayer(Scanner scanner, ArrayList<Player> players) {
        System.out.print("Enter player name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter team name: ");
        String team = scanner.nextLine().trim();

        if (name.isEmpty() || team.isEmpty()) {
            System.out.println("Name and team cannot be empty.");
            return;
        }

        int appearances = readNonNegativeInt(scanner, "Enter appearances: ");
        int goals = readNonNegativeInt(scanner, "Enter goals: ");
        int assists = readNonNegativeInt(scanner, "Enter assists: ");

        Player player = new Player(name, team, appearances, goals, assists);
        players.add(player);

        System.out.println("Player added successfully.");
    }

    private static int readNonNegativeInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();

            try {
                int value = Integer.parseInt(input);

                if (value >= 0) {
                    return value;
                }

                System.out.println("Please enter a non-negative number.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }

    private static void displayPlayers(ArrayList<Player> players) {
        if (players.isEmpty()) {
            System.out.println("No players have been added yet.");
            return;
        }

        System.out.println("\n=== Player List ===");

        for (Player player : players) {
            System.out.println(player);
        }
    }
}
