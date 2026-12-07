public class Fish {
    private String name;
    private String species;
    private int[] feedings;

    public Fish(String name, String species) {
        this.name = name;
        this.species = species;
        this.feedings = new int[7];
    }

    // REQ 04
    public Fish(String name) {
        this(name, "Unknown");
    }

    public String getName() {
        return name;
    }

    public String getSpecies() {
        return species;
    }

    public int[] getFeedings() {
        return feedings;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public void setFeedings(int[] feedings) {
        this.feedings = feedings;
    }

    // REQ 05
    public void feed(int day, int grams) {
        feedings[day] += grams;
    }

    // REQ 06
    public int totalFed() {
        int sum = 0;
        for (int i = 0; i < 7; i++) {
            sum += feedings[i];
        }
        return sum;
    }

    // REQ 07
    public int busiestDay() {
        int ans = 0;
        int max = -1;
        for (int i = 0; i < 7; i++) {
            if (feedings[i] > max) {
                max = feedings[i];
                ans = i;
            }
        }
        return ans;
    }

    // REQ 08
    public int[] copyFeedings() {
        int[] a = new int[7];
        for (int i = 0; i < 7; i++) {
            a[i] = feedings[i];
        }
        return a;
    }

    // REQ 09
    public Integer lastFeeding() {
        Integer ans = null;
        for (int i = 0; i < 7; i++) {
            if (feedings[i] > 0) {
                ans = i;
            }
        }
        return ans;
    }

    // REQ 10
    public String toString() {
        return name + " (" + species + ")";
    }

    // REQ 11
    public boolean equals(Fish other) {
        if (other == null) {
            return false;
        }
        return this.name.equals(other.getName()) && this.species.equals(other.getSpecies());
    }
}
