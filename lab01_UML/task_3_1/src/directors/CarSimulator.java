// aka Director
package lab01_UML.task_3_1.src.directors;

import lab01_UML.task_3_1.src.buiders.CarBuilder;
import lab01_UML.task_3_1.src.cars.Car;

public class CarSimulator {

    private CarBuilder builder;
    private Car car;

    public CarSimulator() {
        this.builder = new CarBuilder();
    }

    public Car buildCar() {
        this.car = builder.getResult(null, null);
        return this.car;
    }

}