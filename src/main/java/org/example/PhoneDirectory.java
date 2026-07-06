package org.example;

import java.util.*;
import java.util.stream.Collectors;

public class PhoneDirectory {
    private final Map<String, Set<String>> directory;

    public PhoneDirectory() {
        this.directory = new HashMap<>();
    }

    public void add(String surname, String phoneNumber) {
        directory.computeIfAbsent(surname, k -> new HashSet<>()).add(phoneNumber);
    }

    public List<String> get(String surname) {
        Set<String> phones = directory.get(surname);
        if (phones == null || phones.isEmpty()) {
            return Collections.emptyList();
        }
        return phones.stream().sorted().collect(Collectors.toList());
    }

    public static void main(String[] args) {
        PhoneDirectory pd = new PhoneDirectory();

        pd.add("Иванов", "+79001112233");
        pd.add("Петров", "+79004445566");
        pd.add("Сидоров", "+79007778899");

        pd.add("Иванов", "+79100001122");
        pd.add("Иванов", "+79200003344");

        pd.add("Иванов", "+79001112233");

        System.out.println("Поиск номера для Иванова: " + pd.get("Иванов"));
        System.out.println("Поиск номера для Петрова: " + pd.get("Петров"));

        System.out.println("Поиск номера для Смирнова: " + pd.get("Смирнов"));
    }
}
