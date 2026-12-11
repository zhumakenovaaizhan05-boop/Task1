package service;

import java.util.List;
import java.util.Scanner;

public interface GenericService<T> {

    Scanner SCANNER = new Scanner(System.in);

    String add(List<T> t);

    T getById(Long id);

    String removeByName(String name);

    List<T> getAll();

    List<T> sortByName();

    List<T> filterByGender();

    List<T> clear();
}

