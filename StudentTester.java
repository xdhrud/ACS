public class StudentTester {
    public static void main(String[] args) {
        Student john = new Student("John");
        Student jane = new Student("Jane", 11);
        Student joe = new Student("Joe", 1000);
        Student leo = new Student("Leo", 9999999);
        john.toString();
        jane.toString();
        joe.toString();
        leo.toString();
        leo.getGrade();
        jane.setGrade(leo.getGrade());
        jane.setName(leo.getName());
        jane.setId(leo.getId());
        System.out.println(leo.equals(jane));

    }
}
