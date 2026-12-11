
import db.Database;
import model.Gender;
import model.Person;
import model.Animal;
import service.lmp.PersonServicelmpl;
import service.lmp.AnimalServicelmpl;

import java.util.List;

void main(String[] args) {

        Database database = new Database();

        PersonServicelmpl personService =
                new PersonServicelmpl(database);

        AnimalServicelmpl animalService =
                new AnimalServicelmpl(database);


        List<Person> persons = List.of(
                new Person(1L, "Aizhan", 21, Gender.Female),
                new Person(2L, "Ali", 23, Gender.Male),
                new Person(3L, "Amina", 20, Gender.Female),
                new Person(4L, "Bek", 25, Gender.Male)
        );



        List<Animal> animals = List.of(
                new Animal(1L, "Cat", 2, Gender.Female),
                new Animal(2L, "Dog", 3, Gender.Male),
                new Animal(3L, "Lion", 5, Gender.Male),
                new Animal(4L, "Rabbit", 1, Gender.Female)
        );



        System.out.println("===== PERSON =====");

        System.out.println(personService.add(persons));

        System.out.println("\nGet By ID:");
        System.out.println(personService.getById(1L));

        System.out.println("\nGet All:");
        System.out.println(personService.getAll());

        System.out.println("\nSort By Name:");
        System.out.println(personService.sortByName());

        System.out.println("\nFilter By Gender:");
        System.out.println(personService.filterByGender());

        System.out.println("\nRemove By Name:");
        System.out.println(personService.removeByName("Ali"));

        System.out.println("\nAfter Remove:");
        System.out.println(personService.getAll());



        System.out.println("\n===== ANIMAL =====");

        System.out.println(animalService.add(animals));

        System.out.println("\nGet By ID:");
        System.out.println(animalService.getById(1L));

        System.out.println("\nGet All:");
        System.out.println(animalService.getAll());

        System.out.println("\nSort By Name:");
        System.out.println(animalService.sortByName());

        System.out.println("\nFilter By Gender:");
        System.out.println(animalService.filterByGender());

        System.out.println("\nRemove By Name:");
        System.out.println(animalService.removeByName("Dog"));

        System.out.println("\nAfter Remove:");
        System.out.println(animalService.getAll());



        System.out.println("\nClear Persons:");
        System.out.println(personService.clear());

        System.out.println("\nClear Animals:");
        System.out.println(animalService.clear());
    }


