public class Player {
    private String name;
    private String team;
    private int appearances;
    private int goals;
    private int assists;

    public Player(String name, String team, int appearances, int goals, int assists) {
        this.name = name;
        this.team = team;
        this.appearances = appearances;
        this.goals = goals;
        this.assists = assists;
    }

    public String getName() {
        return name;
    }

    public String getTeam() {
        return team;
    }

    public int getAppearances() {
        return appearances;
    }

    public int getGoals() {
        return goals;
    }

    public int getAssists() {
        return assists;
    }

    @Override
    public String toString() {
        return name + " (" + team + ") - Appearances: " + appearances
                + ", Goals: " + goals + ", Assists: " + assists;
    }
}
