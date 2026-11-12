public class QuizScore {
    private String typed;

    public QuizScore(String typed) {
        this.typed = typed;
    }

    public String getTyped() {
        return typed;
    }

    public Integer getPoints() {
        String pts = "";
        for (int i = 0; i < typed.length(); i++) {
            char c = typed.charAt(i);
            if (c == '/') {
                break;
            }
            pts += c;
        }
        return ParseTools.parseOrNull(pts);
    }

    public Integer getOutOf() {
        String pts = "";
        boolean passed = false;
        for (int i = 0; i < typed.length(); i++) {
            char c = typed.charAt(i);
            if (c == '/') {
                passed = true;
                continue;
            }
            if (passed) {
                pts += c;
            }
        }
        return ParseTools.parseOrNull(pts);
    }

    public Double percent() {
        if (getPoints() == null || getOutOf() == null) {
            return null;
        }
        return getPoints() * 100.0 / getOutOf();
    }

    public boolean isPerfect() {
        if (getPoints() == null || getOutOf() == null) {
            return false;
        }
        return getPoints().equals(getOutOf());
    }

    public boolean isDecimal(String text) {
        boolean seen = false;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (i == 0 && c == '.') {
                continue;
            }
            if (c == '.') {
                if (seen == true) {
                    return false;
                }
                seen = true;
                continue;
            }
            if (!Character.isDigit(c)) {
                return false;
            }
        } 
        return true;
    }

    public boolean sameScoreAs(QuizScore other) {
        if (this.getPoints() == null || other.getPoints() == null || 
                this.getOutOf() == null || other.getOutOf() == null) {
            return false;
        }
        return this.getPoints() == other.getPoints() && this.getOutOf() == other.getOutOf();
    }
}
