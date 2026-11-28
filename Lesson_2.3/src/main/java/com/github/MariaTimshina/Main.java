package com.github.MariaTimshina;

public class Main {

    // ==================== Задание 1-2: класс Product ====================
    static class Product {
        String name;
        String productionDate;
        String manufacturer;
        String country;
        double price;
        boolean isBooked;

        public Product(String name, String productionDate, String manufacturer,
                       String country, double price, boolean isBooked) {
            this.name = name;
            this.productionDate = productionDate;
            this.manufacturer = manufacturer;
            this.country = country;
            this.price = price;
            this.isBooked = isBooked;
        }

        public void printInfo() {
            System.out.println("Название: " + name);
            System.out.println("Дата производства: " + productionDate);
            System.out.println("Производитель: " + manufacturer);
            System.out.println("Страна: " + country);
            System.out.println("Цена: " + price);
            System.out.println("Забронирован: " + (isBooked ? "да" : "нет"));
            System.out.println("-----------------------------");
        }
    }

    // ==================== Задание 3: класс Park ====================
    static class Park {
        // Внутренний класс — аттракцион
        class Attraction {
            String name;
            String workingHours;
            double price;

            public Attraction(String name, String workingHours, double price) {
                this.name = name;
                this.workingHours = workingHours;
                this.price = price;
            }

            public void printInfo() {
                System.out.println("Аттракцион: " + name);
                System.out.println("Время работы: " + workingHours);
                System.out.println("Стоимость: " + price);
                System.out.println("-----------------------------");
            }
        }
    }

    // ==================== main ====================
    public static void main(String[] args) {

        // ---------- Задание 2: массив из 5 товаров ----------
        Product[] productsArray = new Product[5];

        productsArray[0] = new Product("Samsung S25 Ultra", "01.02.2025",
                "Samsung Corp.", "Korea", 5599, true);
        productsArray[1] = new Product("iPhone 17 Pro", "15.09.2025",
                "Apple Inc.", "USA", 6499, false);
        productsArray[2] = new Product("Xiaomi 15", "20.03.2025",
                "Xiaomi Corp.", "China", 3299, true);
        productsArray[3] = new Product("Google Pixel 10", "10.10.2025",
                "Google LLC", "USA", 4999, false);
        productsArray[4] = new Product("Huawei P80", "05.05.2025",
                "Huawei Technologies", "China", 3899, true);

        System.out.println("========== ТОВАРЫ ==========");
        for (Product product : productsArray) {
            product.printInfo();
        }

        // ---------- Задание 3: аттракционы ----------
        System.out.println("========== АТТРАКЦИОНЫ ==========");
        Park park = new Park();

        Park.Attraction a1 = park.new Attraction("Колесо обозрения", "10:00 - 22:00", 350);
        Park.Attraction a2 = park.new Attraction("Американские горки", "11:00 - 21:00", 500);
        Park.Attraction a3 = park.new Attraction("Комната страха", "12:00 - 23:00", 400);

        a1.printInfo();
        a2.printInfo();
        a3.printInfo();
    }
}