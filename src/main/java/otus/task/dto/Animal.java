package otus.task.dto;

import otus.task.data.animals.Color;

public abstract class Animal {
    private Integer id;
    private String name;
    private int age;
    private int weight;
    private Color color;

// ХЗ, правильно-ли столько сеттеров\геттеров?
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public String getType() {
        return this.getClass().getSimpleName();
    }

    public void say() {
        System.out.println("Я говорю");
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Тип: %s | Привет! Меня зовут %s, мне %d %s, я вешу - %d кг, мой цвет - %s",
                id, getType(), name, age, getAgeSuffix(), weight, getColorValue());
    }

    private String getColorValue() {
        if (color == null) {
            return "неизвестный";
        }
        return color.getValue();
    }

    private String getAgeSuffix() {
        int remainder10 = age % 10;
        int remainder100 = age % 100;
        if (remainder10 == 1 && remainder100 != 11) {
            return "год";
        }
        if (remainder10 >= 2 && remainder10 <= 4 && remainder100 != 12 && remainder100 != 13 && remainder100 != 14) {
            return "года";
        }
        return "лет";
    }
}