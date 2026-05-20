package Task3.Extended;

import Task3.Base.EngineType;

public class SportsCar extends PassengerCar {
    private boolean isTurbo;

    public SportsCar() {
        super();
        this.isTurbo = false;
    }

    // Требование D: Цепочка конструкторов (Sports -> Passenger -> Vehicle)
    public SportsCar(String model, int year, EngineType engine, int seats, boolean isTurbo) {
        super(model, year, engine, seats);
        this.isTurbo = isTurbo;
    }

    public boolean isTurbo() { return isTurbo; }
    public void setTurbo(boolean turbo) { isTurbo = turbo; }

    @Override
    public String toString() {
        //return super.toString() + ", Турбо: " + (isTurbo ? "Да" : "Нет");
        return super.toString() + ", Турбированный: " + (isTurbo ? "Да" : "Нет");
    }

    // Требование E: Перегрузка методов (полиморфизм)
    @Override
    public void start() {
        System.out.println("Спорткар с ревом заводится! Vroom!");
    }
}