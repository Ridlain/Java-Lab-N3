package Task1;

public class Star extends CelestialBody {
    private double temperature; // в Кельвинах

    public Star() { super(); this.temperature = 3000.0; }
    public Star(String name, double mass, double radius, double temperature) {
        super(name, mass, radius);
        setTemperature(temperature);
    }

    public double getTemperature() { return temperature; }
    public void setTemperature(double temperature) {
        if (temperature <= 0) throw new IllegalArgumentException("Температура должна быть > 0 K");
        this.temperature = temperature;
    }

    @Override
    public String getTypeDescription() { return "Звезда"; }

    @Override
    public String toString() {
        return String.format("%s, температура: %.2f K", super.toString(), temperature);
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        Star star = (Star) obj;
        return Double.compare(star.temperature, temperature) == 0;
    }
}