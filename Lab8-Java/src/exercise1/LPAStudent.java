package exercise1;

public class LPAStudent extends Student {
    private final double percentComplete;
    public LPAStudent(int id, String name, String course, int year, double percentComplete) {
        super(id, name, course, year);
        if (!Double.isFinite(percentComplete) || percentComplete < 0 || percentComplete > 100)
            throw new IllegalArgumentException("Completion must be between 0 and 100");
        this.percentComplete = percentComplete;
    }
    public double getPercentComplete() { return percentComplete; }
    @Override
    public boolean matchFieldValue(String fieldName, String value) {
        if (fieldName.equalsIgnoreCase("percentComplete") || fieldName.equalsIgnoreCase("percent"))
            return percentComplete <= Double.parseDouble(value);
        return super.matchFieldValue(fieldName, value);
    }
    @Override
    public String toString() { return super.toString() + " %6.2f%%".formatted(percentComplete); }
}
