package Task1;

public class GasGiant extends Planet {
    private boolean hasRings;

    public GasGiant() { super(); this.hasRings = false; }
    public GasGiant(String name, double mass, double radius, int satelliteCount, boolean hasRings) {
        super(name, mass, radius, satelliteCount);
        this.hasRings = hasRings;
    }

    public boolean hasRings() { return hasRings; }
    public void setHasRings(boolean hasRings) { this.hasRings = hasRings; }

    @Override
    public String getTypeDescription() { return "Газовый гигант"; }

    @Override
    public String toString() {
        return String.format("%s, наличие колец: %b", super.toString(), hasRings);
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        GasGiant gasGiant = (GasGiant) obj;
        return hasRings == gasGiant.hasRings;
    }
}