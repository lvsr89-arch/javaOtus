package otus.task;

import otus.task.dao.AnimalTable;
import otus.task.data.animals.Color;
import otus.task.data.Command;
import otus.task.dto.Animal;
import otus.task.factory.AnimalFactory;
import otus.task.factory.AnimalType;
import otus.task.utils.ConnectionManager;

import java.util.List;
import java.util.Scanner;

public class AnimalApp {

    public static void main(String[] args) {
        AnimalFactory animalFactory = new AnimalFactory();
        AnimalTable animalTable = new AnimalTable();

        Scanner scanner = new Scanner(System.in);
        Command currentCommand = null;

        while (currentCommand != Command.EXIT) {
            currentCommand = getCommand(scanner);

            switch (currentCommand) {
                case LIST:
                    List<Animal> animals = animalTable.findAll();
                    if (animals.isEmpty()) {
                        System.out.println("Список пуст");
                    } else {
                        for (Animal animal : animals) {
                            System.out.println(animal);
                        }
                    }
                    break;

                case ADD:
                    Animal animal = createAnimal(scanner, animalFactory);
                    animalTable.save(animal);
                    break;

                case EDIT:
                    editAnimal(scanner, animalTable);
                    break;
            }
        }
    }

    private static Animal createAnimal(Scanner scanner, AnimalFactory animalFactory) {
        AnimalType animalType = getAnimalType(scanner);
        Animal animal = animalFactory.create(animalType);

        System.out.println("Введите имя животного");
        animal.setName(scanner.nextLine());

        System.out.println("Введите возраст");
        animal.setAge(checkNumber(scanner));

        System.out.println("Введите вес");
        animal.setWeight(checkNumber(scanner));

        System.out.println("Введите цвет");
        String colorInput = scanner.nextLine().toUpperCase().trim();

        if (!Color.COLORS.contains(colorInput)) {
            animal.setColor(Color.UNDEFINED);
            System.out.println("Не понял что ты ввёл, поставил неизвестный");
        } else {
            animal.setColor(Color.valueOf(colorInput));
        }

        animal.say();
        return animal;
    }

    private static void editAnimal(Scanner scanner, AnimalTable animalTable) {
        System.out.println("Введите ID животного для редактирования:");
        int id = checkNumber(scanner);

        Animal animal = animalTable.findById(id);
        if (animal == null) {
            System.out.println(id + " не найдено");
            return;
        }

        System.out.println(animal);

        System.out.println("Введите новое имя :");
        String newName = scanner.nextLine();
        if (!newName.trim().isEmpty()) {
            animal.setName(newName);
        }

        System.out.println("Введите новый возраст :");
        String ageInput = scanner.nextLine();
        if (!ageInput.trim().isEmpty()) {
            animal.setAge(Integer.parseInt(ageInput));
        }

        System.out.println("Введите новый вес :");
        String weightInput = scanner.nextLine();
        if (!weightInput.trim().isEmpty()) {
            animal.setWeight(Integer.parseInt(weightInput));
        }

        System.out.println("Введите новый цвет :");
        String colorInput = scanner.nextLine();
        if (!colorInput.trim().isEmpty()) {
            String upperColor = colorInput.toUpperCase();
            if (Color.COLORS.contains(upperColor)) {
                animal.setColor(Color.valueOf(upperColor));
            } else {
                System.out.println("Неизвестный цвет, оставлен прежний");
            }
        }

        animalTable.update(animal);
        System.out.println("OK");
    }

    private static Command getCommand(Scanner scanner) {
        String commandInput = null;
        while (Command.doesNotContain(commandInput)) {
            if (commandInput != null) {
                System.out.println("Введена неверная команда");
            }
            System.out.printf("Введите одну из команд (%s) :", String.join("/", Command.NAMES));
            commandInput = scanner.nextLine();
        }
        return Command.fromString(commandInput);
    }

    private static AnimalType getAnimalType(Scanner scanner) {
        String animalTypeInput = null;
        while (AnimalType.doesNotContain(animalTypeInput)) {
            if (animalTypeInput != null) {
                System.out.println("Неверный тип животного");
            }
            System.out.printf("Выберете тип животного (%s) :", String.join("/", AnimalType.TYPES));
            animalTypeInput = scanner.nextLine();
        }
        return AnimalType.fromString(animalTypeInput);
    }

    private static int checkNumber(Scanner scanner) {
        while (true) {
            String input = scanner.nextLine();
            if (!input.matches("^\\d{1,9}?$")) {
                System.out.println("Попробуй ещё раз");
                continue;
            }
            return Integer.parseInt(input);
        }
    }
}