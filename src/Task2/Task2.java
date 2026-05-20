package Task2;

import Task1.CelestialBody;
import Task1.Star;
import Task1.Planet;
import Task1.GasGiant;
import Task1.Task1;

public final class Task2 {
    public static void Test(CelestialBody[] spaceObjects)
    {
        System.out.println("\n=== ДИНАМИЧЕСКАЯ ИДЕНТИФИКАЦИЯ ТИПОВ (ЗАПРОСЫ) ===");

        // 1. Средняя температура всех звёзд
        double avgTemp = getAverageStarTemperature(spaceObjects);
        System.out.printf("Средняя температура всех звёзд: %.2f K%n", avgTemp);

        // 2. Сумма масс всех планет, не являющихся газовыми гигантами
        double sumMassPlanets = getSumMassOfNonGasGiantPlanets(spaceObjects);
        System.out.printf("Сумма масс всех планет (не газовые гиганты): %.2e кг%n", sumMassPlanets);

        // 3. Максимальный радиус газовых гигантов с кольцами
        double maxRadiusRings = getMaxRadiusOfRingedGasGiants(spaceObjects);
        System.out.printf("Максимальный радиус газовых гигантов с кольцами: %.2f км%n", maxRadiusRings);
    }

    /**
     * 1. Средняя температура всех звёзд.
     * Динамическая идентификация: instanceof Star
     */
    public static double getAverageStarTemperature(CelestialBody[] spaceObjects) {
        double sum = 0.0;
        int count = 0;
        for (CelestialBody body : spaceObjects) {
            if (body instanceof Star) {
                // Приведение типа только после успешной проверки
                sum += ((Star) body).getTemperature();
                count++;
            }
        }
        return count == 0 ? 0.0 : sum / count;
    }

    /**
     * 2. Сумма масс всех планет, не являющихся газовыми гигантами.
     * Динамическая идентификация: instanceof Planet && !(instanceof GasGiant)
     */
    public static double getSumMassOfNonGasGiantPlanets(CelestialBody[] spaceObjects) {
        double sum = 0.0;
        for (CelestialBody body : spaceObjects) {
            // instanceof проверяет и наследников, поэтому явно исключаем GasGiant
            if (body instanceof Planet && !(body instanceof GasGiant)) {
                sum += body.getMass();
            }
        }
        return sum;
    }

    /**
     * 3. Максимальный радиус газовых гигантов с кольцами.
     * Динамическая идентификация: instanceof GasGiant
     */
    public static double getMaxRadiusOfRingedGasGiants(CelestialBody[] spaceObjects) {
        double maxRadius = 0.0;
        for (CelestialBody body : spaceObjects) {
            if (body instanceof GasGiant) {
                // Безопасное приведение типа (downcasting)
                GasGiant gasGiant = (GasGiant) body;
                if (gasGiant.hasRings() && gasGiant.getRadius() > maxRadius) {
                    maxRadius = gasGiant.getRadius();
                }
            }
        }
        return maxRadius;
    }

    static void main() {
        CelestialBody[] spaceObjectsTestArray = Task1.CreateSpaceObjectsTestArray();
        Task2.Test(spaceObjectsTestArray);
    }
}
