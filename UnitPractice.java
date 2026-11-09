public class UnitPractice {

    // Read REQ 02
    public String alarmClock(int day, boolean vacation) {
        boolean weekday = day > 0 && day < 6;
        if (weekday && !vacation) {
            return "7:00";
        }
        if (weekday && vacation || !weekday && !vacation) {
            return "10:00";
        }
        return "off";
    }

    // Read REQ 03
    public boolean makesSix(int a, int b) {
        if (a == 6 || b == 6) {
            return true;
        }
        if (a + b == 6) {
            return true;
        }
        if (a - b == 6 || b - a == 6) {
            return true;
        }
        return false;
    }

    // Read REQ 04
    public int ticketPrize(int a, int b, int c) {
        if (a == 2 && b == 2 && c == 2) {
            return 10;
        }
        if (a == b && b == c) {
            return 5;
        }
        if (b != a && c != a) {
            return 1;
        }
        return 0;
    }

    // Read REQ 05
    public String fizzBuzzLabel(String str) {
        boolean f = str.charAt(0) == 'f';
        boolean b = str.charAt(str.length() - 1) == 'b';
        if (f && b) {
            return "FizzBuzz";
        }
        if (f) {
            return "Fizz";
        }
        if (b) {
            return "Buzz";
        }
        return str;
    }

    // Read REQ 06
    public String doubleChar(String str) {
        String ans = "";
        for (char c : str.toCharArray()) {
            ans += c;
            ans += c;
        }
        return ans;
    }

    // Read REQ 07
    public int countHi(String str) {
        boolean flag = false;
        int cnt = 0;
        for (char c : str.toCharArray()) {
            if (c == 'h') {
                flag = true;
                continue;
            }
            if (flag && c == 'i') {
                cnt++;
                continue;
            }
            flag = false;
        }
        return cnt;
    }

    // Read REQ 08
    public boolean catsEqualDogs(String str) {
        int cat = 0;
        int dog = 0;

        for (int i = 0; i < str.length() - 3; i++) {
            char c1 = str.charAt(i);
            char c2 = str.charAt(i + 1);
            char c3 = str.charAt(i + 2);
            if (("" + c1 + c2 + c3).equals("cat")) {
                cat++;
            }
            else if (("" + c1 + c2 + c3).equals("dog")) {
                dog++;
            }
        }

        if (cat == dog) {
            return true;
        }
        return false;
    }

    // Read REQ 09
    public int countCode(String str) {
        int cnt = 0;

        for (int i = 0; i < str.length() - 4; i++) {
            char c1 = str.charAt(i);
            char c2 = str.charAt(i + 1);
            if (("" + c1 + c2).equals("co")) {
                cnt++;
            }
        }

        return cnt;
    }

    // Read REQ 10
    public String repeatEnd(String str, int n) {
        String ans = "";
        String substr = str.substring(str.length() - 1 - n, str.length() - 1);
        for (int i = 0; i < n; i++) {
            ans += substr;
        }
        return ans;
    }

    // Read REQ 11
    public String firstTwo(String str) {
        if (str.length() == 0) {
            return "**";
        }
        if (str.length() == 1) {
            return str + "*";
        }
        return str.substring(0, 2);
    }

    // Read REQ 12
    public int countEvens(int[] nums) {
        int cnt = 0;
        for (int n : nums) {
            if (Math.abs(n) % 2 == 0) {
                cnt++;
            }
        }
        return cnt;
    }

    // Read REQ 13
    public boolean has22(int[] nums) {
        boolean flag = false;
        for (int n : nums) {
            if (flag && n == 2) {
                return true;
            }
            if (n == 2) {
                flag = true;
                continue;
            }
            flag = false;
        }
        return false;
    }
}
