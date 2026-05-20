package Task1;

public abstract class CelestialBody {
    private String name;
    private double mass;    // в кг
    private double radius;  // в км

    // Конструкторы
    public CelestialBody() {
        this("Неизвестное небесное тело", 0.0, 0.0);
    }

    public CelestialBody(String name, double mass, double radius) {
        setName(name);
        setMass(mass);
        setRadius(radius);
    }

    // Свойства с проверкой ограничений
    public String getName() { return name; }
    public void setName(String name) {
        if (name == null || name.trim().isEmpty())
            throw new IllegalArgumentException("Название не может быть пустым или null");
        this.name = name.trim();
    }

    public double getMass() { return mass; }
    public void setMass(double mass) {
        if (mass <= 0) throw new IllegalArgumentException("Масса должна быть > 0");
        this.mass = mass;
    }

    public double getRadius() { return radius; }
    public void setRadius(double radius) {
        if (radius <= 0) throw new IllegalArgumentException("Радиус должен быть > 0");
        this.radius = radius;
    }

    // Виртуальный метод (переопределяется в наследниках)
    public String getTypeDescription() {
        return "Небесное тело";
    }

    @Override
    public String toString() {
        return String.format("%s: название='%s', масса=%.2e кг, радиус=%.2f км",
                getTypeDescription(), name, mass, radius);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        CelestialBody that = (CelestialBody) obj;
        return Double.compare(this.mass, that.mass) == 0 &&
               Double.compare(this.radius, that.radius) == 0 &&
               this.name.compareTo(that.name) == 0;
    }
}