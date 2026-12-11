package service.lmp;

import db.Database;
import model.Animal;
import service.GenericService;
import model.Gender;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;


public class AnimalServicelmpl implements GenericService <Animal> {

    private Database database;

    public AnimalServicelmpl(Database database) {
        this.database = database;
    }

    @Override
    public String add(List<Animal> t) {
        database.animals.addAll(t);
        return "Animals added successfully!";
    }

    @Override
    public Animal getById(Long id) {
        return database.animals.stream()
                .filter(a -> a.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public String removeByName(String name) {
        boolean removed = database.animals.removeIf(
                a -> a.getName().equalsIgnoreCase(name)
        );

        if (removed) {
            return "Animal removed successfully!";
        }

        return "Animal not found!";
    }

    @Override
    public List<Animal> getAll() {
        return database.animals;
    }

    @Override
    public List<Animal> sortByName() {
        System.out.println("1. Ascending");
        System.out.println("2. Descending");

        int choice = GenericService.SCANNER.nextInt();

        if (choice == 1) {
            return database.animals.stream()
                    .sorted(Comparator.comparing(Animal::getName))
                    .collect(Collectors.toList());

        } else if (choice == 2) {
            return database.animals.stream()
                    .sorted(
                            Comparator.comparing(Animal::getName).reversed()
                    )
                    .collect(Collectors.toList());
        }

        return new ArrayList<>();
    }

    @Override
    public List<Animal> filterByGender() {
        System.out.println("1. Female");
        System.out.println("2. Male");

        int choice = GenericService.SCANNER.nextInt();

        Gender gender;

        if (choice == 1) {
            gender = Gender.Female;
        } else if (choice == 2) {
            gender = Gender.Male;
        } else {
            return new ArrayList<>();
        }

        return database.animals.stream()
                .filter(a -> a.getGender() == gender)
                .collect(Collectors.toList());
    }

    @Override
    public List<Animal> clear() {
        database.animals.clear();
        return database.animals;
    }
}
