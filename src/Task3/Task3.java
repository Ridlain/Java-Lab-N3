package Task3;

import Task3.Base.EngineType;
import Task3.Base.Movable; // Импорт интерфейса
import Task3.Extended.PassengerCar;
import Task3.Extended.SportsCar;

import java.util.ArrayList;
import java.util.List;

public class Task3 {
    public static void Test() {
        System.out.println("=== ЧАСТЬ 3: НАСЛЕДОВАНИЕ, ИНТЕРФЕЙСЫ, ПАКЕТЫ ===\n");

        // Требование D: Демонстрация конструкторов
        System.out.println("--- Создание объектов ---");
        PassengerCar sedan = new PassengerCar("Toyota Camry", 2018, EngineType.GASOLINE, 5);
        
        // Сработает инициализатор (Требование F)
        SportsCar sports = new SportsCar("Ferrari 488", 2021, EngineType.GASOLINE, 2, true);

        // Требование E: Демонстрация перегрузки методов
        System.out.println("\n--- Перегрузка методов ---");
        sedan.start();         // Обычный запуск
        sedan.start(10);       // Запуск с параметром
        sports.start();        // Переопределенный метод в дочернем классе

        // Требование H: Массив (или список), хранящий объекты интерфейса
        System.out.println("\n--- Массив интерфейса Movable (Требование H) ---");
        
        // В этот список можно класть любые классы, реализующие Movable
        List<Movable> fleet = new ArrayList<>();
        
        fleet.add(new PassengerCar("BMW 5 Series", 2020, EngineType.DIESEL, 4));
        fleet.add(sports);
        fleet.add(sedan);

        for (Movable vehicle : fleet) {
            System.out.println(" > " + vehicle.toString());
        }
        
        // Требование B: Демонстрация Get/Set через интерфейс (если добавить методы в интерфейс)
        // Или просто через объект:
        System.out.println("\n--- Изменение свойств (Set) ---");
        sports.setYear(2022);
        System.out.println("Обновленный год Ferrari: " + sports.getYear());
    }

    static void main() {
        Task3.Test();
    }
}