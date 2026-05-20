import Task1.CelestialBody;
import Task1.Task1;
import Task2.Task2;
import Task3.Task3;

class Main {
    public void main(String[] args) {
        CelestialBody[] spaceObjectsTestArray = Task1.CreateSpaceObjectsTestArray();
        Task1.Test(spaceObjectsTestArray);
        Task2.Test(spaceObjectsTestArray);

        Task3.Test();
    }
}