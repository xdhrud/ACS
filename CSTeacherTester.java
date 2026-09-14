public class CSTeacherTester {
    public static void main(String[] args) {
        CSTeacher MrTheiss = new CSTeacher("MrTheiss", 10000, "Java", true);
        CSTeacher MsKaufman = new CSTeacher("MsKaufman", 999,"Python", false);
        MrTheiss.interact("whats ur favorite language");
        MsKaufman.interact("whats ur favorite language");
        MrTheiss.auraFarm(999);
        MsKaufman.auraFarm(67);
        MrTheiss.auraBattle(MsKaufman);
    }
}
