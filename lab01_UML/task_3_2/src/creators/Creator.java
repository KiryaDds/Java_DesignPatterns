package lab01_UML.task_3_2.src.creators;

import lab01_UML.task_3_2.src.products.Product;

public abstract class Creator {

    public abstract Product createProduct();

    public void someOperation() {
        Product p = createProduct();
        p.doSomething();
    }
    
}