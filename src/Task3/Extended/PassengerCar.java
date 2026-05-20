package Task3.Extended;

import Task3.Base.EngineType;
import Task3.Base.Vehicle;

public class PassengerCar extends Vehicle {
    protected int seats;

    // Требование D: Вызов конструктора базового класса
    public PassengerCar() {
        super(); // неявный вызов
        this.seats = 4;
    }

    public PassengerCar(String model, int year, EngineType engine, int seats) {
        super(model, year, engine); // Явный вызов конструктора предка
        this.seats = seats;
    }

    public int getSeats() { return seats; }
    public void setSeats(int seats) { this.seats = seats; }

    @Override
    public String toString() {
        // Использование наследования для получения данных от предка
        return super.toString() + ", Мест: " + seats;
    }
}