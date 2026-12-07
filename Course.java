public class Course {
    private String courseName;
    private StudentRecord[] enrolledStudents;

    public Course(String courseName, StudentRecord[] enrolledStudents) {
        this(courseName);
        this.enrolledStudents = enrolledStudents;
    }

    public Course(String courseName) {
        this.courseName = courseName;
        enrolledStudents = new StudentRecord[0];
    }

    public String getCourseName() {
        return courseName;
    }
    public StudentRecord[] getEnrolledStudents() {
        return enrolledStudents;
    }

    public String toString() {
        String ans = "";
        ans += "== " + courseName + " ==\n";
        for (int i = 0; i < enrolledStudents.length; i++) {
            ans += (i + 1) + ".) " + enrolledStudents[i].toString() + "\n";
        }
        return ans; 
    }

    public String findBestStudent() {
        int index = 0;
        double max = 0;
        int idx = 0;
        for (StudentRecord student : enrolledStudents) {
            if (student.getFinalAverage() > max) {
                index = idx;
                max = student.getFinalAverage();
            }
            idx++;
        }
        return enrolledStudents[index].getName();
    }

    public double calculateTestAverage(int testNumber) {
        double sum = 0;
        int cnt = 0;
        for (StudentRecord student : enrolledStudents) {
            cnt++;
            sum += student.getScores()[testNumber];
        }
        return sum / cnt;
    }

    public void addStudent(StudentRecord newStudent) {
        if (newStudent == null) { return; }

        StudentRecord[] temp = new StudentRecord[enrolledStudents.length + 1];
        for (int i = 0; i < enrolledStudents.length; i++) {
            temp[i] = enrolledStudents[i];
        }
        temp[temp.length - 1] = newStudent;
        enrolledStudents = temp;
    }

    public void addStudent(String name, int[] scores) {
        StudentRecord[] temp = new StudentRecord[enrolledStudents.length + 1];
        for (int i = 0; i < enrolledStudents.length; i++) {
            temp[i] = enrolledStudents[i];
        }
        if (scores == null) {
            temp[temp.length - 1] = new StudentRecord(name);
            return;
        }
        temp[temp.length - 1] = new StudentRecord(name, scores);
        enrolledStudents = temp;
    }

    public boolean isRanked() {
        boolean first = true;
        StudentRecord prev = enrolledStudents[0];
        for (StudentRecord s : enrolledStudents) {
            if (first) {
                first = false;
                continue;
            }
            if (s.compareTo(prev) > 0) {
                return false;
            }
            prev = s;
        }
        return true;
    }

    public int rankOf(StudentRecord student) {
        int rank = 1;
        for (StudentRecord s : enrolledStudents) {
            if (student.compareTo(s) >= 0) {
                return rank;
            }
            rank++;
        }
        return rank;
    }
}
