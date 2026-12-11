package service.lmp;

import db.Database;
import model.Person;
import service.GenericService;
import model.Gender;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;


public class PersonServicelmpl implements GenericService <Person> {

    private Database database;
    public PersonServicelmpl(Database database) {
        this.database = database;
    }

    @Override
    public String add(List<Person> t) {
        database.users.addAll(t);
        return "Persons added successfully!";
    }

    @Override
    public Person getById(Long id) {
        for (Person person : database.users) {
            if (person.getId().equals(id)) {
                return person;
            }
        }
        return null;
    }

    @Override
    public String removeByName(String name) {
        Iterator<Person> iterator = database.users.iterator();

        while (iterator.hasNext()) {
            Person person = iterator.next();

            if (person.getName().equalsIgnoreCase(name)) {
                iterator.remove();
                return "Person removed successfully!";
            }
        }

        return "Person not found!";
    }

    @Override
    public List<Person> getAll() {
        return database.users;
    }

    @Override
    public List<Person> sortByName() {
        System.out.println("1. Ascending");
        System.out.println("2. Descending");

        int choice = GenericService.SCANNER.nextInt();
        List<Person> sorted = new ArrayList<>(database.users);

        if (choice == 1) {
            sorted.sort(Comparator.comparing(Person::getName));
        } else if (choice == 2) {
            sorted.sort(
                    Comparator.comparing(Person::getName).reversed()
            );
        }

        return sorted;
    }

    @Override
    public List<Person> filterByGender() {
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

        List<Person> filtered = new ArrayList<>();

        for (Person person : database.users) {
            if (person.getGender() == gender) {
                filtered.add(person);
            }
        }

        return filtered;
    }

    @Override
    public List<Person> clear() {
        database.users.clear();
        return database.users;
    }
}
