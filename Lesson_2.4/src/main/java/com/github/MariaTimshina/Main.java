package com.github.MariaTimshina;
public class Main {

    // ==========================================
    // ЗАДАНИЕ 1: Животные, Коты, Собаки и Миска
    // ==========================================

    // Базовый класс Животное
    static class Animal {
        String name;
        static int countAnimals = 0; // Счетчик всех животных

        public Animal(String name) {
            this.name = name;
            countAnimals++;
        }

        public void run(int distance) {
            System.out.println(name + " пробежал " + distance + " м.");
        }

        public void swim(int distance) {
            System.out.println(name + " проплыл " + distance + " м.");
        }
    }

    // Класс Собака
    static class Dog extends Animal {
        static int countDogs = 0;

        public Dog(String name) {
            super(name);
            countDogs++;
        }

        @Override
        public void run(int distance) {
            if (distance <= 500) {
                super.run(distance);
            } else {
                System.out.println(name + " не может пробежать " + distance + " м. (максимум 500 м.)");
            }
        }

        @Override
        public void swim(int distance) {
            if (distance <= 10) {
                super.swim(distance);
            } else {
                System.out.println(name + " не может проплыть " + distance + " м. (максимум 10 м.)");
            }
        }
    }

    // Класс Кот
    static class Cat extends Animal {
        static int countCats = 0;
        boolean isFull; // Сытость

        public Cat(String name) {
            super(name);
            this.isFull = false; // При создании кот голоден
            countCats++;
        }

        @Override
        public void run(int distance) {
            if (distance <= 200) {
                super.run(distance);
            } else {
                System.out.println(name + " не может пробежать " + distance + " м. (максимум 200 м.)");
            }
        }

        @Override
        public void swim(int distance) {
            System.out.println(name + " не умеет плавать!");
        }

        // Метод для еды из миски
        public void eat(Bowl bowl, int appetite) {
            if (bowl.food >= appetite) {
                bowl.food -= appetite;
                this.isFull = true;
                System.out.println(name + " съел " + appetite + " еды и наелся.");
            } else {
                System.out.println(name + " не стал есть, так как в миске мало еды (нужно " + appetite + ", а есть " + bowl.food + ").");
            }
        }
    }

    // Класс Миска
    static class Bowl {
        int food;

        public Bowl(int food) {
            this.food = food;
        }

        public void addFood(int amount) {
            if (amount > 0) {
                food += amount;
                System.out.println("В миску добавили " + amount + " еды. Теперь там " + food + ".");
            }
        }
    }

    // ==========================================
    // ГЛАВНЫЙ МЕТОД ДЛЯ ЗАПУСКА
    // ==========================================
    public static void main(String[] args) {
        System.out.println("========== ЗАДАНИЕ 1: ЖИВОТНЫЕ ==========");

        // Создаем животных
        Dog dog1 = new Dog("Бобик");
        Cat cat1 = new Cat("Барсик");
        Cat cat2 = new Cat("Мурка");

        // Проверяем ограничения
        System.out.println("\n--- Проверка бега и плавания ---");
        dog1.run(600); // Собака не может больше 500
        dog1.run(150); // Собака бежит
        dog1.swim(15); // Собака не может больше 10
        dog1.swim(5);  // Собака плывет

        cat1.run(250); // Кот не может больше 200
        cat1.run(150); // Кот бежит
        cat1.swim(5);  // Кот не умеет плавать

        System.out.println("\n--- Подсчет животных ---");
        System.out.println("Всего животных: " + Animal.countAnimals);
        System.out.println("Собак: " + Dog.countDogs);
        System.out.println("Котов: " + Cat.countCats);

        System.out.println("\n--- Кормление котов ---");
        Cat[] catsArray = {cat1, cat2};
        Bowl bowl = new Bowl(15); // В миске 15 еды

        // Просим всех котов покушать (каждому нужно по 10 еды)
        for (Cat cat : catsArray) {
            cat.eat(bowl, 10);
        }

        System.out.println("\nИнформация о сытости:");
        for (Cat cat : catsArray) {
            System.out.println(cat.name + " сыт? -> " + cat.isFull);
        }

        System.out.println("\n--- Добавление еды в миску ---");
        bowl.addFood(20); // Добавляем еду в миску
        cat2.eat(bowl, 10); // Пробуем покормить второго кота снова
        System.out.println(cat2.name + " сыт? -> " + cat2.isFull);
    }
}