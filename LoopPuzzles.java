public class LoopPuzzles {

    // Read REQ 02
    public int stepsToOne(int start) {
        int steps = 0;
        int val = start;
        if (start < 1) {
            return -1;
        }
        while (val != 1) {
            if (val % 2 == 0) {
                val /= 2;
            }
            else {
                val = val * 3 + 1;
            }
            steps++;
        }
        return steps;
    }

    // Read REQ 03
    public int sumDigits(int n) {
        n = Math.abs(n);
        int sum = 0;
        int num = n;
        while (num > 0) {
            sum += num % 10;
            num /= 10;
        }
        return sum;
    }

    // Read REQ 04
    public int reverseDigits(int n) {
        int ans = 0;
        int num = n;
        num = Math.abs(num);
        while (num > 0) {
            ans = ans * 10 + num % 10;
            num /= 10;
        }
        return ans * Integer.signum(n);
    }

    // Read REQ 05
    public boolean isPowerOfThree(int n) {
        if (n == 1) {
            return true;
        }
        if (n % 3 != 0) {
            return false;
        }
        while (n >= 1) {
            if (n == 1) {
                return true;
            }
            n /= 3;
        }
        return false;
    }

    // Read REQ 06
    public int firstRunningTotalAbove(int limit) {
        int ans = 0;
        int i = 1;
        while (ans <= limit) {
            ans += i;
            i++;
        }
        return ans;
    }

    // Read REQ 07
    public String readUntilSentinel(String csv, String sentinel) {
        String unread = csv;
        String ans = "";
        String token;
        while (!unread.equals("")) {
            int commaIndex = unread.indexOf(",");
            if (commaIndex == -1) {
                token = unread;
                unread = "";
            }
            else {
                token = unread.substring(0, commaIndex);
                unread = unread.substring(commaIndex + 1);
            }
            if (token.equals(sentinel)) {
                break;
            }
            if (ans.equals("")){
                ans = token;
            }
            else {
                ans = ans + " " + token;
            }
        }
        return ans;
    }

    public int countDigits(int n) {
        n = Math.abs(n);
        int cnt = 0;
        do {
            cnt++;
            n /= 10;
        } while(n > 0);
        return cnt;
    }

    public int startWithMostSteps(int limit) {
        int max = -1;
        int ans = limit;
        for (int i = 1; i <= limit; i++) {
            if (stepsToOne(i) > max) {
                max = stepsToOne(i);
                ans = i;
            }
        }
        return ans;
    }
}
