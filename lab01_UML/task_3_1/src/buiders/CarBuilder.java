package lab01_UML.task_3_1.src.buiders;

import lab01_UML.task_3_1.src.cars.Car;
import lab01_UML.task_3_1.src.components.Engine;
import lab01_UML.task_3_1.src.components.Wheel;

public class CarBuilder {

    public Car getResult(Engine engine, Wheel wheel) {
        return new Car(engine, wheel);
    }
    
}