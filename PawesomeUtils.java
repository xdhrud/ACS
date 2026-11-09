public class PawesomeUtils {
    public static char generateDogChar(int dogId) {
        int sum = 0;
        for (int i = 0; i < 3; i++) {
            sum += dogId % 10;
            dogId /= 10;
        }
        return (char) (sum % 10 + 70);
    }

    public static String generateDogTag(int dogId, char dogChar) {
        return "" + dogId + dogChar;
    }

    public static int validateDogId(int dogId) {
        if (dogId >= 100 && dogId <= 999) {
            return dogId;
        }
        return (int) (Math.random() * 900 + 100);
    }

    public static boolean hasValidTag(Dog dog) {
        return dog.getDogId() == validateDogId(dog.getDogId());
    }

    public static String pickup(Dog dog, String person) {
        if (dog == null) {
            return "no dog bruh";
        }
        if (person.equals(dog.getOwnerName())) {
            dog.setStillInFacility(false);
            return dog.getName() + " just dipped";
        }
        return dog.getName() + "'s owner is not " + person;
    }

    public static int convertAgeToHumanAge(Dog dog) {
        if (dog.getAge() == 1) {
            return 15;
        }
        if (dog.getAge() == 2) {
            return 24;
        }
        return (dog.getAge() - 2) * 5;
    }

    public static int convertAgeToDogYears(int humanYears) {
        if (humanYears <= 15) {
            return 1;
        }
        if (humanYears <= 24) {
            return 2;
        }
        return (humanYears - 24) / 5 + 2;
    }

}
