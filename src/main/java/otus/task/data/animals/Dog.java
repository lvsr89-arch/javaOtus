package otus.task.data.animals;

import otus.task.dto.Animal;


public class Dog extends Animal {
    @Override
    public void say() {
        System.out.println("Гав");
    }
}
