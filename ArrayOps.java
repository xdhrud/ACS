public class ArrayOps {

    // Read REQ 02
    public String toText(int[] nums) {
        String ans = "[";
        boolean first = true;
        for (int n : nums) {
            if (!first) {
                ans += ", ";
            }
            ans += n;
            first = false;
        }
        ans += "]";
        return ans;
    }

    // Read REQ 03
    public int[] numbersFrom(int start, int end) {
        if (end <= start) {
            return new int[0];
        }
        int[] nums = new int[end - start];
        int idx = 0;
        for (int i = start; i < end; i++) {
            nums[idx] = i;
            idx++;
        }
        return nums;
    }

    // Read REQ 04
    public double averageLength(String[] words) {
        double sum = 0;
        int n = 0;
        for (String s : words) {
            n++;
            sum += s.length();
        }
        return n == 0 ? 0 : sum / n;
    }

    // Read REQ 05
    public boolean hasWord(String[] words, String target) {
        for (String s : words) {
            if (s.equals(target)) {
                return true;
            }
        }
        return false;
    }

    // Read REQ 06
    public int indexOfLongest(String[] words) {
        if (words.length == 0) {
            return -1;
        }
        int max = -1;
        int ans = 0;
        int idx = 0;
        for (String s : words) {
            if (s.length() > max) {
                max = s.length();
                ans = idx;
            }
            idx++;
        }
        return ans;
    }

    // Read REQ 07
    public boolean isIncreasing(int[] nums) {
        int prev = 0;
        boolean first = true;
        for (int n : nums) {
            if (first) {
                prev = n;
                first = false;
                continue;
            }
            if (n <= prev) {
                return false;
            }
            prev = n;
        }
        return true;
    }

    // Read REQ 08
    public int[] reversed(int[] nums) {
        if (nums.length == 0) {
            return new int[0];
        }
        int[] ans = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            ans[i] = nums[nums.length - i - 1];
        }
        return ans;
    }

    // Read REQ 09
    public int[] removeAndShift(int[] nums, int index) {
        if (index == nums.length - 1) {
            nums[nums.length - 1] = 0;
            return nums;
        }
        for (int i = index + 1; i < nums.length; i++) {
            nums[i - 1] = nums[i];
        }
        nums[nums.length - 1] = 0;
        return nums;
    }

    // Read REQ 10
    public int[] valuesInRange(int[] nums, int low, int high) {
        int count = 0;
        for (int n : nums) {
            if (n <= high && n >= low) {
                count++;
            }
        }
        int[] ans = new int[count];
        int idx = 0;
        for (int n : nums) {
            if (n <= high && n >= low) {
                ans[idx] = n;
                idx++;
            }
        }
        return ans;
    }

    public boolean hasMatchingEnds(int[] nums, int n) {
        for (int i = 0; i < n; i++) {
            if (nums[i] != nums[nums.length + i - n]) {
                return false;
            }
        }
        return true;
    }

    public int sumSkipping13(int[] nums) {
        int sum = 0;
        boolean skip = false;
        for (int n : nums) {
            if (n == 13) {
                skip = true;
                continue;
            }
            if (skip) {
                skip = false;
                continue;
            }
            sum += n;
        }
        return sum;
    }
}
