package otus.task.data.animal;

import otus.task.dto.Animal;


public class Dog extends Animal {
    @Override
    public void say() {
        System.out.println("Гав");
    }
}
