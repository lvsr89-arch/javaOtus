package otus.task.data.animals;

import otus.task.dto.Animal;

public class Cat extends Animal {
    @Override
    public void say() {
        System.out.println("Мяу");
    }
}
