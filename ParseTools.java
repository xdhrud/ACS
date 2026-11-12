public class ParseTools {
    public static double toDouble(String text) {
        return Double.parseDouble(text);
    }

    public static String describeChar(char value) {
        if (Character.isDigit(value)) {
            return "digit";
        }
        if (Character.isLetter(value)) {
            return "letter";
        }
        return "other";
    }

    public static boolean isInteger(String text) {
        if (text == null || text.equals("") || text.equals("-")) {
            return false;
        }
        for (int i = 0; i < text.length(); i++) {
            if (!Character.isDigit(text.charAt(i))) {
                if (i == 0 && text.charAt(i) == '-') {
                    continue;
                }
                return false;
            }
        } 
        return true;
    }

    public static Integer parseOrNull(String text) {
        if (text == null) {
            return null;
        }
        if (ParseTools.isInteger(text)) {
            return Integer.parseInt(text);
        }
        return null;
    }

    public static boolean isDecimal(String text) {
        if (text == null || text.equals("") || text.equals("-")) {
            return false;
        }
        boolean seen = false;
        for (int i = 0; i < text.length(); i++) {
            if (!Character.isDigit(text.charAt(i))) {
                if (i == 0 && text.charAt(i) == '-') {
                    continue;
                }
                if (text.charAt(i) == '.' && !seen) {
                    seen = true;
                    continue;
                }
                return false;
            }
        }
        return true;
    }
}
