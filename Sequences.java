public class Sequences {

    // Read REQ 02
    public int sumOfFirst(int n) {
        int total = 0;
        for (int i = 0; i <= n; i++) {
            total += i;
        }
        return total;
    }

    // Read REQ 03
    public String countUp(int start, int limit) {
        String result = "";
        if (limit < start) {
            return "";
        }
        int i;
        for (i = start; i < limit; i++) {
            result = result + i + " ";
        }
        result += i;
        return result;
    }

    // Read REQ 04
    public String countByThrees(int start, int limit) {
        String result = "";
        int i;
        if (limit < start) {
            return "";
        }
        for (i = start; i < limit; i += 3) {
            result = result + i + " ";
        }
        result += i;
        return result;
    }

    // Read REQ 05
    public int productOfFirst(int n) {
        int result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    // Read REQ 06
    public int countMultiples(int n, int factor) {
        int count = 0;
        if (factor == 0) {
            return 0;
        }
        for (int i = 1; i <= n; i++) {
            if (i % factor == 0) {
                count++;
            }
        }
        return count;
    }

    // Read REQ 07
    public String repeat(String s, int times) {
        String result = "";
        for (int i = 0; i < times; i++) {
            result += s;
        }
        return result;
    }

    // Read REQ 08
    public int power(int base, int exponent) {
        int result = 1;
        if (exponent <= 0) {
            return 1;
        }
        for (int i = 0; i < exponent; i++) {
            result *= base;
        }
        return result;
    }

    public int sumOfSquares(int n) {
        int ans = 0;
        if (n <= 0) {
            return 0;
        }
        for (int i = 1; i <= n; i++) {
            ans += i*i;
        }
        return ans;
    }

    public int alternatingSum(int n) {
        int ans = 0;
        for (int i = 1; i <= n; i++) {
            if (i % 2 == 1) {
                ans += i;
            }
            else {
                ans -= i;
            }
        }
        return ans;
    }

    public String powersOfTwo(int count) {
        String ans = "";
        if (count <= 0) {
            return "";
        }
        int idx = 1;
        for (int i = 1; i < count; i++) {
            ans = ans + idx + " ";
            idx *= 2;
        }
        ans = ans + idx;
        return ans;
    }

    public String countBy(int start, int limit, int step) {
        String result = "";
        int i;
        if (limit < start) {
            return "";
        }
        for (i = start; i <= limit - step; i += step) {
            result = result + i + " ";
        }
        result += i;
        return result;
    }
}
