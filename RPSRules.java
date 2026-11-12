public class RPSRules {
    public static boolean isValidChoice(String choice) {
        if (choice == null) {
            return false;
        }
        if (choice.equals("rock") || choice.equals("paper") || choice.equals("scissors")) {
            return true;
        }
        return false;
    }

    public static String randomChoice() {
        int choice = (int) (Math.random() * 3);
        switch (choice) {
            case 0:
                return "rock";
            case 1:
                return "paper";
            case 2:
                return "scissors";
            default:
                return "";
        }
    }

    public static boolean beats(String mine, String theirs) {
        if (mine.equals("rock") && theirs.equals("paper") || 
            mine.equals("paper") && theirs.equals("scissors") || 
            mine.equals("scissors") && theirs.equals("rock")) {
            return false;
        }
        if (mine.equals(theirs)) {
            return false;
        }
        return true;
    }
}
