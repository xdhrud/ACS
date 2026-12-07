public class Tank {
    private String tankName;
    private Fish[] residents;

    public Tank(String tankName, Fish[] residents) {
        this.tankName = tankName;
        this.residents = residents;
    }

    public String getTankName() {
        return tankName;
    }

    public Fish[] getResidents() {
        return residents;
    }

    public void setTankName(String tankName) {
        this.tankName = tankName;
    }

    public void setResidents(Fish[] residents) {
        this.residents = residents;
    }

    // REQ 14
    public Fish findByName(String name) {
        Fish ans = null;
        for (Fish f : residents) {
            if (f == null) {
                continue;
            }
            if (f.getName().equals(name)) {
                ans = f;
                break;
            }
        }
        return ans;
    }

    // REQ 15
    public int countSpecies(String species) {
        int cnt = 0;
        for (Fish f : residents) {
            if (f == null) {
                continue;
            }
            if (f.getSpecies().equals(species)) {
                cnt++;
            }
        }
        return cnt;
    }

    // REQ 16
    public String toString() {
        String ans = "Reef Room [";
        boolean first = true;
        for (Fish f : residents) {
            if (f == null) {
                continue;
            }
            if (first) {
                ans += f.getName();
                first = false;
                continue;
            }
            ans += ", ";
            ans += f.getName();
            first = false;
        }
        return ans += "]";
    }

    public Fish[] ofSpecies(String species) {
        int cnt = 0;
        for (Fish f : residents) {
            if (f == null) {
                continue;
            }
            if (f.getSpecies().equals(species)) {
                cnt++;
            }
        }

        Fish[] a = new Fish[cnt];
        int idx = 0;
        for (Fish f : residents) {
            if (f == null) {
                continue;
            }
            if (f.getSpecies().equals(species)) {
                a[idx] = f;
                idx++;
            }
        }
        return a;
    }
}
