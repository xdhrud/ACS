public class StudentRecord implements Comparable<StudentRecord> {
    private String name;
    private int[] scores;

    public StudentRecord(String name, int[] scores) {
        this(name);
        if (scores == null) {
            this.scores = new int[0];
            return;
        }
        this.scores = scores;
    }

    public StudentRecord(String name) {
        this.name = name;
        scores = new int[0];
    }

    public String getName() {
        return name;
    }
    public int[] getScores() {
        return scores;
    }

    public int getTestScore(int testNumber) {
        if (testNumber < 0 || testNumber > scores.length - 1) {
            return -1;
        }
        return scores[testNumber];
    }

    public String toString() {
        String ans = "";
        ans += name + "'s scores: [";
        boolean first = true;
        for (int score : scores) {
            if (first) {
                ans += score;
                first = false;
                continue;
            }
            ans += ", " + score;
        }
        
        return ans + "]";
    }

    public double getAverage(int first, int last) {
        if (scores.length == 0) {
            return 0.0;
        }
        double sum = 0;
        for (int i = first; i <= last; i++) {
            sum += scores[i];
        }
        return sum / (last-first + 1);
    }

    public double getAverage() {
        return getAverage(0, scores.length - 1);
    }

    public boolean hasImproved() {
        int prev = 0;
        boolean first = true;
        for (int score : scores) {
            if (first) {
                prev = score;
                first = false;
                continue;
            }
            if (score < prev) {
                return false;
            }
            prev = score;
        }
        return true;
    }

    public double getFinalAverage() {
        if (this.hasImproved()) {
            return getAverage(scores.length / 2, scores.length - 1);
        }
        return this.getAverage(0, scores.length - 1);
    }

    public int compareTo(StudentRecord other) {
        if (this.getFinalAverage() < other.getFinalAverage()) {
            return 1; // after other
        }
        if (this.getFinalAverage() == other.getFinalAverage() && this.equals(other)) {
            return 0;
        }
        if (this.getFinalAverage() > other.getFinalAverage()) {
            return -1; // before other
        }
        return this.getName().compareTo(other.getName());
    }
}
