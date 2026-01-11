package otus.task.dao;

import otus.task.dto.Animal;
import otus.task.data.animals.Color;
import otus.task.factory.AnimalFactory;
import otus.task.factory.AnimalType;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AnimalTable extends AbsTable {

    public AnimalTable() {
        super(System.getenv("dBTableName"));

        columns.put("id", "bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY");
        columns.put("name", "varchar(15)");
        columns.put("type", "varchar(15)");
        columns.put("age", "int");
        columns.put("weight", "int");
        columns.put("color", "varchar(15)");

        create();
    }

    public void save(Animal animal) {
        String sql = "INSERT INTO " + tableName + " (name, type, age, weight, color) " +
                "VALUES ('" + animal.getName() + "', '" +
                animal.getClass().getSimpleName() + "', " +
                animal.getAge() + ", " +
                animal.getWeight() + ", '" +
                animal.getColor().name() + "')";

        try {
            connectionManager.executeUpdate(sql);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public List<Animal> findAll() {
        List<Animal> animals = new ArrayList<>();
        String sql = "SELECT * FROM " + tableName;

        try {
            ResultSet rs = connectionManager.executeQuery(sql);

            while (rs.next()) {
                animals.add(mapRowToAnimal(rs));
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return animals;
    }

    public Animal findById(int id) {
        String sql = "SELECT * FROM " + tableName + " WHERE id = " + id;

        try {
            ResultSet rs = connectionManager.executeQuery(sql);

            if (rs.next()) {
                return mapRowToAnimal(rs);
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    public void update(Animal animal) {
        String sql = "UPDATE " + tableName + " SET " +
                "name = '" + animal.getName() + "', " +
                "age = " + animal.getAge() + ", " +
                "weight = " + animal.getWeight() + ", " +
                "color = '" + animal.getColor().name() + "' " +
                "WHERE id = " + animal.getId();

        try {
            connectionManager.executeUpdate(sql);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private Animal mapRowToAnimal(ResultSet rs) throws SQLException {
        String type = rs.getString("type");
        Animal animal = createAnimalByType(type);

        animal.setId(rs.getInt("id"));
        animal.setName(rs.getString("name"));
        animal.setAge(rs.getInt("age"));
        animal.setWeight(rs.getInt("weight"));

        try {
            animal.setColor(Color.valueOf(rs.getString("color")));
        } catch (IllegalArgumentException e) {
            animal.setColor(Color.UNDEFINED);
        }

        return animal;
    }

    private Animal createAnimalByType(String type) {
        AnimalFactory factory = new AnimalFactory();
        try {
            return factory.create(AnimalType.fromString(type.toLowerCase()));
        } catch (Exception e) {
            return new Animal() {};
        }
    }

}