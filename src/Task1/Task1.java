package Task1;

public final class Task1 {
    public static CelestialBody[] CreateSpaceObjectsTestArray()
    {
        // 1. Создаём массив базового типа (полиморфизм)
        CelestialBody[] spaceObjects = new CelestialBody[20];

        // 5 Звёзд
        spaceObjects[0] = new Star("Солнце", 1.989e30, 696340, 5778);
        spaceObjects[1] = new Star("Сириус", 4.02e30, 1711000, 9940);
        spaceObjects[2] = new Star("Бетельгейзе", 2.38e31, 887000000.0, 3500);
        spaceObjects[3] = new Star("Проксима Центавра", 2.4e29, 107000, 3042);
        spaceObjects[4] = new Star("Вега", 4.2e30, 1728000, 9602);

        // 8 Планет
        spaceObjects[5] = new Planet("Земля", 5.972e24, 6371, 1);
        spaceObjects[6] = new Planet("Марс", 6.417e23, 3389, 2);
        spaceObjects[7] = new Planet("Венера", 4.867e24, 6051, 0);
        spaceObjects[8] = new Planet("Меркурий", 3.301e23, 2439, 0);
        spaceObjects[9] = new Planet("Плутон", 1.309e22, 1188, 5);
        spaceObjects[10] = new Planet("Луна", 7.342e22, 1737, 0);
        spaceObjects[11] = new Planet("Европа", 4.8e22, 1560, 0);
        spaceObjects[12] = new Planet("Титан", 1.345e23, 2574, 0);

        // 7 Газовых гигантов
        spaceObjects[13] = new GasGiant("Юпитер", 1.898e27, 69911, 95, true);
        spaceObjects[14] = new GasGiant("Сатурн", 5.683e26, 58232, 146, true);
        spaceObjects[15] = new GasGiant("Уран", 8.681e25, 25362, 27, true);
        spaceObjects[16] = new GasGiant("Нептун", 1.024e26, 24622, 16, true);
        spaceObjects[17] = new GasGiant("HD 189733 b", 2.3e27, 115000, 0, false);
        spaceObjects[18] = new GasGiant("WASP-12b", 2.9e27, 190000, 0, false);
        spaceObjects[19] = new GasGiant("TrES-4", 1.8e27, 220000, 0, true);

        return spaceObjects;
    }
    public static void Test(CelestialBody[] spaceObjects)
    {
        // 2. Просмотр массива (демонстрация виртуальных методов)
        System.out.println("=== ИТЕРАЦИЯ ПО МАССИВУ (ПОЛИМОРФИЗМ) ===");
        for (CelestialBody obj : spaceObjects) {
            System.out.println(obj); // Вызывается переопределённый toString()
            System.out.println("-".repeat(40));
        }
        // 3. Демонстрация equals()
        System.out.println("\n=== ПРОВЕРКА equals() ===");
        Planet earth1 = new Planet("Земля", 5.972e24, 6371, 1);
        Planet earth2 = new Planet("Земля", 5.972e24, 6371, 1);
        System.out.println("earth1.equals(earth2): " + earth1.equals(earth2));
        System.out.println("earth1.equals(spaceObjects[5]): " + earth1.equals(spaceObjects[5]));
        // Попытка нарушить ограничения
        try {
            System.out.println("\n=== Попытка нарушить ограничения ===");
            System.out.println("spaceObjects[0].setMass(-100);");
            spaceObjects[0].setMass(-100); // Выбросит IllegalArgumentException
        }
        catch (IllegalArgumentException argumentException) {
            System.out.println(argumentException.toString());
        }
    }
    public static void main() {
        CelestialBody[] spaceObjectsTestArray = CreateSpaceObjectsTestArray();
        Task1.Test(spaceObjectsTestArray);
    }
}