package otus.task.data.animals.birds;

import otus.task.dto.Animal;

public class Duck extends Animal implements Flying {
    @Override
    public void fly() {

    }

    @Override
    public void say() {
        System.out.println("Кря");
    }
}
