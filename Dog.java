public class Dog {
    private String name;
    private String ownerName;
    private int age;
    private int dogId;
    private String dogTag;
    private boolean stillInFacility;

    private static int dogsCreated = 0;

    public Dog() {
        name = "Unnamed";
        ownerName = "Unknown";
        age = 1;
        dogId = 100;
        dogTag = "100G";
        stillInFacility = true;
        
        dogsCreated++;
    }

    public Dog(String name, String ownerName, int age, int dogId) {
        this.name = name;
        this.ownerName = ownerName;
        this.age = age;
        this.dogId = dogId;

        dogsCreated++;
    }

    public static int getDogsCreated() {
        return dogsCreated;
    }

    public String getName() {
        return name;
    }
    public String getOwnerName() {
        return ownerName;
    }
    public int getAge() {
        return age;
    }
    public int getDogId() {
        return dogId;
    }
    public String getDogTag() {
        return dogTag;
    }
    public boolean isStillInFacility() {
        return stillInFacility;
    }

    public void setName(String name) {
        this.name = name;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public void setDogTag(String dogTag) {
        this.dogTag = dogTag;
    }
    public void setStillInFacility(boolean stillInFacility) {
        this.stillInFacility = stillInFacility;
    }

    public void setDogId(int dogId) {
        this.dogId = PawesomeUtils.validateDogId(dogId);
    }

    public String toString() {
        return name + ", " + age + ", " + ownerName + ", that " + name + 
            (stillInFacility ? " is still in the facility" : " is not in the facility ") + 
                ", " + dogTag;
    }

    public boolean equals(Dog other) {
        if (other == null) {
            return false;
        }
        if (this.name.equals(other.getName()) && this.ownerName.equals(other.getOwnerName()) && 
            this.age == other.getAge() && this.dogId == other.getDogId()) {
            return true;
        }
        return false;
    }

}
