package com.github.MariaTimshina;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PhoneBook {
    // Храним фамилию и список телефонов
    private Map<String, List<String>> book = new HashMap<>();

    // Метод добавления записи
    public void add(String surname, String phoneNumber) {
        // Если фамилии еще нет, создаем для нее новый список
        if (!book.containsKey(surname)) {
            book.put(surname, new ArrayList<>());
        }
        // Добавляем номер в список телефонов этой фамилии
        book.get(surname).add(phoneNumber);
    }

    // Метод поиска по фамилии
    public void get(String surname) {
        List<String> phones = book.get(surname);
        if (phones != null) {
            System.out.println("Телефоны для фамилии " + surname + ": " + phones);
        } else {
            System.out.println("Записей для фамилии " + surname + " не найдено.");
        }
    }
}