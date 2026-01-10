package otus.task.dao;
import otus.task.dto.Animal;
import otus.task.utils.ConnectionManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AnimalTable extends AbsTable {
    ConnectionManager connectionManager;
    public AnimalTable() {
        super("animal_lavrikov");
        this.connectionManager = ConnectionManager.getInstance();

        columns.put("id", "bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY");
        columns.put("name", "varchar(15)");
        columns.put("type", "varchar(15)");
        columns.put("age", "int");
        columns.put("weight", "int");
        columns.put("color", "varchar(15)");

        create();
    }

    public List<Animal> findAll() {
        List<Animal> animals = new ArrayList<>();

        try (ResultSet r = connectionManager.executeQuery("SELECT * FROM animal_lavrikov")) {
            while (r.next()) {
                animals.add(new Animal(r.getInt("id"), r.getString("name"),
                        r.getString("type"), r.getInt("age"),
                        r.getInt("weight"), r.getString("color")) {
                };
            }
        } catch (Exception e) {
            System.out.println("Я не смошгла подклюшиться к БД");
        }
        return animals;
    }


}
