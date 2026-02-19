package lab01_UML.task_3_1.src.cars;

import lab01_UML.task_3_1.src.components.Engine;
import lab01_UML.task_3_1.src.components.Wheel;

public class Car {

    private final Engine engine;
    private final Wheel wheel;

    public Car(Engine engine, Wheel wheel) {
        this.engine = engine;
        this.wheel = wheel;
    }
    
}