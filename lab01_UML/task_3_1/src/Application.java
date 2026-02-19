package lab01_UML.task_3_1.src;

import lab01_UML.task_3_1.src.cars.Car;
import lab01_UML.task_3_1.src.directors.CarSimulator;

public class Application {
    
    public static void main(String[] args) {

        CarSimulator director = new CarSimulator();

        Car exampleCar = director.buildCar();
        System.out.println("Example car: " + exampleCar);
    }

}
