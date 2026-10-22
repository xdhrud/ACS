public class Phrase {

    private String text;

    public Phrase(String newText) {
        text = newText;
    }

    public String getText() {
        return text;
    }

    // Read REQ 03
    public String reversed() {
        String ans = "";
        for (int i = text.length() - 1; i >= 0; i--) {
            ans += text.charAt(i);
        }
        return ans;
    }

    // Read REQ 04
    public int countChar(char target) {
        int cnt = 0;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == target) {
                cnt++;
            }
        }
        return cnt;
    }

    // Read REQ 05
    public boolean isAllDigits() {
        if (text.equals("")) {
            return false;
        }
        for (int i = 0; i < text.length(); i++) {
            if (!((int) text.charAt(i) >= 48 && (int) text.charAt(i) <= 57)) {
                return false;
            }
        }
        return true;
    }

    // Read REQ 06
    public int countAdjacentPairs() {
        int cnt = 0;
        char prev = 'c', c;
        for (int i = 0; i < text.length(); i++) {
            c = text.charAt(i);
            if (i != 0 && c == prev) {
                cnt++;
            }
            prev = c;
        }
        return cnt;
    }

    // Read REQ 07
    public int countOccurrences(String target) {
        int cnt = 0;
        for (int i = 0; i <= text.length() - target.length(); i++) {
            String sub = text.substring(i, i + target.length());
            if (sub.equals(target)) {
                cnt++;
            }
        }
        return cnt;
    }

    // Read REQ 08
    public String capitalizeWords() {
        boolean cap = true;
        String ans = "";
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == ' ') {
                cap = true;
                ans += c;
            }
            else if (cap) {
                ans += Character.toUpperCase(c);
                cap = false;
            }
            else {
                ans += c;
            }
        }
        return ans;
    }

    // Read REQ 09
    public boolean isPalindrome() {
        int n = text.length();
        String newstr = text.toLowerCase();
        if (newstr.equals(null) || newstr.equals("")) {
            return true;
        }
        for (int i = 0; i < n / 2 + 1; i++) {
            char c1 = newstr.charAt(i);
            char c2 = newstr.charAt(n - i - 1);
            if (c1 != c2) {
                return false;
            }
        }
        return true;
    }

    public String everyNthChar(int n) {
        String ans = "";
        for (int i = 0; i < text.length(); i++) {
            if (i % n == 0) {
                ans += text.charAt(i);
            }
        }
        return ans;
    }

    public boolean isPalindromeIgnoringSpaces() {
        int n = text.length();
        String str1 = text.toLowerCase();
        String str2 = "";
        for (int i = 0; i < n; i++) {
            char c = str1.charAt(i);
            if (c == ' ') {
                continue;
            }
            str2 += c;
        }

        n = str2.length();
        if (str2.equals(null) || str2.equals("")) {
            return true;
        }
        for (int i = 0; i < n / 2 + 1; i++) {
            char c1 = str2.charAt(i);
            char c2 = str2.charAt(n - i - 1);
            if (c1 != c2) {
                return false;
            }
        }
        return true;
    }
 }
