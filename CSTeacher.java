public class CSTeacher {
    private String name;
    private double heightInInches;
    private long aura;
    private boolean isTeaching;
    private String favoriteLanguage;
    private boolean goodatchess;
    
    CSTeacher(String name, double heightInInches, String favoriteLanguage, boolean goodatchess) {
        this.name = name;
        this.heightInInches = heightInInches;
        aura = 0;
        isTeaching = false;
        this.favoriteLanguage = favoriteLanguage;
        this.goodatchess = goodatchess;
    }

    public boolean isTeaching() {
        return isTeaching;
    }

    public void sendToClass() {
        isTeaching = true;
    }

    public void endClass() {
        isTeaching = false;
    }

    public void interact(String question) {
        System.out.println("yo");
        System.out.println("\"" + question + "\" is really interesting");
        System.out.println("the best language in the world is " + favoriteLanguage);
    }

    public void auraFarm(int aura) {
        this.aura += aura * heightInInches;
    }

    public long checkAura() {
        return aura;
    }

    public void auraBattle(CSTeacher opponent) {
        CSTeacher winner = null;

        System.out.println(this.name + " challenged " + opponent.name + " to an aura battle!");
        if (this.aura > opponent.aura) {
            winner = this;
        }
        else if (opponent.aura > this.aura) {
            winner = opponent;
        }
        else {
            System.out.println("tie");
            return;
        }
        System.out.println(winner.name + " wins!");
    }

    public boolean chessgame(boolean goodatchess){
        if (isTeaching){
            return true;
        } else {
            if (goodatchess){
                return false;
            } else {
                return true;
            }
        }
    }
}
