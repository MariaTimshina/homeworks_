package com.github.MariaTimshina;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class Homework {

    public static void main(String[] args) {
        System.out.println("--- ЗАДАНИЕ 1: СТУДЕНТЫ ---");
        task1();

        System.out.println("\n--- ЗАДАНИЕ 2: ТЕЛЕФОННЫЙ СПРАВОЧНИК ---");
        task2();
    }

    public static void task1() {
        // 1. Создаем коллекцию
        Set<Student> students = new HashSet<>();

        Student s1 = new Student("Иван", "Группа А", 1);
        s1.addGrade("Математика", 5);
        s1.addGrade("Физика", 4);

        Student s2 = new Student("Петр", "Группа Б", 2);
        s2.addGrade("Математика", 2);
        s2.addGrade("Физика", 3); // Средний балл 2.5 (будет удален)

        Student s3 = new Student("Анна", "Группа А", 1);
        s3.addGrade("Математика", 5);
        s3.addGrade("Физика", 5); // Средний балл 5.0 (будет переведена)

        Student s4 = new Student("Мария", "Группа В", 3);
        s4.addGrade("Математика", 3);
        s4.addGrade("Физика", 3); // Средний балл 3.0 (будет переведена)

        students.add(s1);
        students.add(s2);
        students.add(s3);
        students.add(s4);

        System.out.println("Исходный список студентов:");
        students.forEach(System.out::println);

        // 2. Метод удаления студентов со средним баллом < 3
        removeBadStudents(students);
        System.out.println("\nПосле удаления должников (средний балл < 3):");
        students.forEach(System.out::println);

        // 3. Метод перевода на следующий курс (средний балл >= 3)
        promoteStudents(students);
        System.out.println("\nПосле перевода на следующий курс:");
        students.forEach(System.out::println);

        // 4. Печать студентов по курсу
        System.out.println("\nСтуденты на 2 курсе:");
        printStudents(students, 2);

        System.out.println("Студенты на 4 курсе:");
        printStudents(students, 4);
    }

    // Метод удаления
    public static void removeBadStudents(Set<Student> students) {
        // Используем Iterator, чтобы безопасно удалять элементы из коллекции во время обхода
        Iterator<Student> iterator = students.iterator();
        while (iterator.hasNext()) {
            Student student = iterator.next();
            if (student.getAverageGrade() < 3.0) {
                iterator.remove();
            }
        }
    }

    // Метод перевода
    public static void promoteStudents(Set<Student> students) {
        for (Student student : students) {
            if (student.getAverageGrade() >= 3.0) {
                student.setCourse(student.getCourse() + 1);
            }
        }
    }

    // Метод печати
    public static void printStudents(Set<Student> students, int course) {
        for (Student student : students) {
            if (student.getCourse() == course) {
                System.out.println(student.getName());
            }
        }
    }
    public static void task2() {
        PhoneBook phoneBook = new PhoneBook();

        // Добавляем записи
        phoneBook.add("Иванов", "+7-900-111-22-33");
        phoneBook.add("Петров", "+7-900-444-55-66");
        phoneBook.add("Иванов", "+7-900-777-88-99"); // Однофамилец
        phoneBook.add("Сидоров", "+7-900-000-00-00");

        // Ищем номера
        System.out.println("Поиск номера для Иванов:");
        phoneBook.get("Иванов"); // Выведет два номера

        System.out.println("\nПоиск номера для Петров:");
        phoneBook.get("Петров"); // Выведет один номер

        System.out.println("\nПоиск номера для Смирнов:");
        phoneBook.get("Смирнов"); // Не найдет
    }

}