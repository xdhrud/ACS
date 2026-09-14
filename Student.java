public class Student {
    private String name;
    private String id;
    private int grade;

    public Student(String newName) {
        name = newName;
        grade = 10;
        id = generateId();
    }

    public Student(String newName, int newGrade) {
        name = newName;
        grade = newGrade;
        id = generateId();
    }

    public String getName() {
        return name;
    }

    public void setName(String newName) {
        name = newName;
    }

    public String getId() {
        return (String) id;
    }

    public void setId(String newId) {
        id = newId;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int newGrade) {
        grade = newGrade;
    }

    public String toString() {
        return "This student's name is " + name + " with a grade of " + grade + " and an id " + id;
    }

    public boolean equals(Student other) {
        if (this.getName().equals(other.getName()) && this.getGrade() == other.getGrade() 
                    && this.getId().equals(other.getId()))   
        {
            return true;
        }
        return false;
    }

    public String generateId() {
        return (int) ((Math.random() * 799) + 100) + "-" + (int) ((Math.random() * 8999) + 1000);
    }
}
