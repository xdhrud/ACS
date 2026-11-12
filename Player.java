public class Player {
    private String name;
    private String choice;

    public Player(String name) {
        this.name = name;
        choice = RPSRules.randomChoice();
    }

    public String getName() {
        return name;
    }
    public String getChoice() {
        return choice;
    }

    public boolean choose(String typed) {
        if (typed == null) {
            return false;
        }
        typed = typed.toLowerCase();
        if (typed.equals("rock") || typed.equals("paper") || typed.equals("scissors")) {
            this.choice = typed;
            return true;
        }
        return false;
    }

    public String toString() {
        return name + " chose " + choice + ".";
    }
}
