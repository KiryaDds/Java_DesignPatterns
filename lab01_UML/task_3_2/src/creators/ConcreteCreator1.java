package lab01_UML.task_3_2.src.creators;

import lab01_UML.task_3_2.src.products.*;

public class ConcreteCreator1 extends Creator {

    @Override
    public Product createProduct() {
        return new Product1();
    }
}
