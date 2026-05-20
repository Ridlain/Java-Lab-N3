package Task1;

public class Planet extends CelestialBody {
    private int satelliteCount;

    public Planet() { super(); this.satelliteCount = 0; }
    public Planet(String name, double mass, double radius, int satelliteCount) {
        super(name, mass, radius);
        setSatelliteCount(satelliteCount);
    }

    public int getSatelliteCount() { return satelliteCount; }
    public void setSatelliteCount(int satelliteCount) {
        if (satelliteCount < 0) throw new IllegalArgumentException("Количество спутников не может быть < 0");
        this.satelliteCount = satelliteCount;
    }

    @Override
    public String getTypeDescription() { return "Планета"; }

    @Override
    public String toString() {
        return String.format("%s, спутников: %d", super.toString(), satelliteCount);
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        Planet planet = (Planet) obj;
        return satelliteCount == planet.satelliteCount;
    }
}