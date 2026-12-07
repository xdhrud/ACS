import java.util.Scanner;

public class RPSGame {
    private Player player;
    private Player computer;

    public RPSGame(Player player, Player computer) {
        this.player = player;
        this.computer = computer;
    }

    public Player getPlayer() {
        return player;
    }
    public Player getComputer() {
        return computer;
    }

    public String winner() {
        if (player.getChoice().equals(computer.getChoice())) {
            return "tie";
        }
        return RPSRules.beats(player.getChoice(), computer.getChoice()) ? 
            player.getName() : "Computer";
    }

    public static int readRounds(Scanner input) {
        System.out.print("How many rounds? ");
        String userAnswer = input.nextLine();
        return Integer.parseInt(userAnswer);
    }

    public void readChoice(Scanner input) {
        String userAnswer;
        while (true) {
            System.out.println("Rock, paper, or scissors?");
            userAnswer = input.nextLine();
            if (player.choose(userAnswer)) {
                break;
            }
        }

    }

    public String describeOutcome() {
        if (winner().equals(player.getName())) {
            return player.getChoice() + " beats " + computer.getChoice() + ", you win!";
        }
        if (winner().equals("Computer")) {
            return computer.getChoice() + " beats " + player.getChoice() + ", you lose!";
        }
        return "both chose " + player.getChoice() + ", tied!";
    }

    public static int readRoundsChecked(Scanner input) {
        String userAnswer;
        while (true) {
            userAnswer = input.nextLine();
            if (ParseTools.isInteger(userAnswer)) {
                break;
            }
        }
        return Integer.parseInt(userAnswer);
    }
}
