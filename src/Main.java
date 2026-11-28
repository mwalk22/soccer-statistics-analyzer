import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Player> players = loadPlayers();
        boolean running = true;

        while (running) {
            System.out.println("\n=== Soccer Statistics Analyzer ===");
            System.out.println("1. Add player");
            System.out.println("2. View all players");
            System.out.println("3. Search players");
            System.out.println("4. Compare players");
            System.out.println("5. Rank players");
            System.out.println("6. Save players");
            System.out.println("7. Exit");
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
                    searchPlayers(scanner, players);
                    break;
                case "4":
                    System.out.println("Comparison feature coming soon.");
                    break;
                case "5":
                    System.out.println("Ranking feature coming soon.");
                    break;
                case "6":
                    savePlayers(players);
                    break;
                case "7":
                    running = false;
                    System.out.println("Exiting Soccer Statistics Analyzer.");
                    break;
                default:
                    System.out.println("Invalid option. Please select 1-7.");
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

    private static void searchPlayers(Scanner scanner, ArrayList<Player> players) {
        if (players.isEmpty()) {
            System.out.println("No players available to search.");
            return;
        }

        System.out.print("Enter a player name or team to search: ");
        String query = scanner.nextLine().trim().toLowerCase();

        if (query.isEmpty()) {
            System.out.println("Search term cannot be empty.");
            return;
        }

        boolean found = false;

        for (Player player : players) {
            if (player.getName().toLowerCase().contains(query)
                    || player.getTeam().toLowerCase().contains(query)) {
                System.out.println(player);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No players matched your search.");
        }
    }

    private static void savePlayers(ArrayList<Player> players) {
        File directory = new File("data");

        if (!directory.exists() && !directory.mkdirs()) {
            System.out.println("Could not create data directory.");
            return;
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter("data/players.csv"))) {
            writer.println("name,team,appearances,goals,assists");

            for (Player player : players) {
                writer.println(escapeCsv(player.getName()) + ","
                        + escapeCsv(player.getTeam()) + ","
                        + player.getAppearances() + ","
                        + player.getGoals() + ","
                        + player.getAssists());
            }

            System.out.println("Players saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving player data: " + e.getMessage());
        }
    }

    private static ArrayList<Player> loadPlayers() {
        ArrayList<Player> players = new ArrayList<>();
        File file = new File("data/players.csv");

        if (!file.exists()) {
            System.out.println("No saved player data found. Starting with an empty list.");
            return players;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            reader.readLine(); // Skip the header

            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                try {
                    ArrayList<String> fields = parseCsvLine(line);

                    if (fields.size() != 5) {
                        System.out.println("Skipping malformed player record.");
                        continue;
                    }

                    String name = fields.get(0);
                    String team = fields.get(1);
                    int appearances = Integer.parseInt(fields.get(2));
                    int goals = Integer.parseInt(fields.get(3));
                    int assists = Integer.parseInt(fields.get(4));

                    if (appearances < 0 || goals < 0 || assists < 0) {
                        System.out.println("Skipping record with negative statistics.");
                        continue;
                    }

                    players.add(new Player(name, team, appearances, goals, assists));
                } catch (IllegalArgumentException e) {
                    System.out.println("Skipping invalid player record.");
                }
            }

            System.out.println("Loaded " + players.size() + " players.");
        } catch (IOException e) {
            System.out.println("Error loading player data: " + e.getMessage());
        }

        return players;
    }

    private static ArrayList<String> parseCsvLine(String line) {
        ArrayList<String> fields = new ArrayList<>();
        StringBuilder field = new StringBuilder();
        boolean inQuotes = false;

        for (int i = 0; i < line.length(); i++) {
            char character = line.charAt(i);

            if (character == '"') {
                if (inQuotes && i + 1 < line.length() && line.charAt(i + 1) == '"') {
                    field.append('"');
                    i++;
                } else {
                    inQuotes = !inQuotes;
                }
            } else if (character == ',' && !inQuotes) {
                fields.add(field.toString());
                field.setLength(0);
            } else {
                field.append(character);
            }
        }

        fields.add(field.toString());
        return fields;
    }

    private static String escapeCsv(String value) {
        return "\"" + value.replace("\"", "\"\"") + "\"";
    }
}
