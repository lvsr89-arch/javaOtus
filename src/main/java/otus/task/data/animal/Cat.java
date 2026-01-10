package otus.task.data.animal;

import otus.task.dto.Animal;

public class Cat extends Animal {
    @Override
    public void say() {
        System.out.println("Мяу");
    }
}
