package Task3.Base;

public class Vehicle implements Movable {
    protected String model;
    protected int year;
    protected EngineType engine; // Требование C (Enum поле)

    // Требование F: Инициализатор (Instance Initializer)
    {
        System.out.println(">> [INIT] Создается новый экземпляр транспорта...");
        // Инициализация по умолчанию, если параметры не переданы
        this.model = "Неизвестное транспортное средство";
        this.year = 2020;
        this.engine = EngineType.GASOLINE;
    }

    // Требование D: Перегрузка конструкторов
    public Vehicle() {
        // Вызывает инициализатор
    }

    public Vehicle(String model, int year, EngineType engine) {
        // В данном случае поля присваиваются явно, 
        // но в наследниках мы будем использовать super(...).
        this.model = model;
        this.year = year;
        this.engine = engine;
    }

    // Требование B: Методы доступа (Getters/Setters)
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public EngineType getEngine() { return engine; }
    public void setEngine(EngineType engine) { this.engine = engine; }

    // Требование E: Перегрузка методов
    public void start() {
        System.out.println("Транспорт заводится...");
    }

    public void start(int ignitionTime) {
        System.out.println("Транспорт заводится... (время прогрева: " + ignitionTime + " сек)");
    }

    @Override
    public String toString() {
        return "Модель: " + model + ", Год: " + year + ", Двигатель: " + engine;
    }
}