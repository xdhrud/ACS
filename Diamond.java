public class Diamond {
    public static void main(String[] args) {
        int cnt = 1;
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < cnt; j++) System.out.print("*");
            cnt += 2;
            System.out.println();
        }
        cnt -= 2;
        for (int i = 0; i < 5; i++) {
            cnt -= 2;
            for (int j = 0; j < cnt; j++) System.out.print("*");
            System.out.println();
        }
    }
}
