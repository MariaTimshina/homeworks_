package com.github.MariaTimshina;
public class MainShapes {

    // ==========================================
    // ЗАДАНИЕ 2: Геометрические фигуры
    // ==========================================

    interface Shape {
        String getFillColor();
        String getBorderColor();

        // Дефолтные методы для расчета периметра и площади (по умолчанию 0)
        default double getPerimeter() {
            return 0;
        }

        default double getArea() {
            return 0;
        }

        // Дефолтный метод для вывода информации
        default void printInfo() {
            System.out.println("Фигура: " + this.getClass().getSimpleName());
            System.out.println("Периметр: " + String.format("%.2f", getPerimeter()));
            System.out.println("Площадь: " + String.format("%.2f", getArea()));
            System.out.println("Цвет фона: " + getFillColor());
            System.out.println("Цвет границ: " + getBorderColor());
            System.out.println("-----------------------------");
        }
    }

    // Круг
    static class Circle implements Shape {
        double radius;
        String fillColor;
        String borderColor;

        public Circle(double radius, String fillColor, String borderColor) {
            this.radius = radius;
            this.fillColor = fillColor;
            this.borderColor = borderColor;
        }

        @Override
        public String getFillColor() { return fillColor; }
        @Override
        public String getBorderColor() { return borderColor; }

        @Override
        public double getPerimeter() { return 2 * Math.PI * radius; }
        @Override
        public double getArea() { return Math.PI * radius * radius; }
    }

    // Прямоугольник
    static class Rectangle implements Shape {
        double width, height;
        String fillColor;
        String borderColor;

        public Rectangle(double width, double height, String fillColor, String borderColor) {
            this.width = width;
            this.height = height;
            this.fillColor = fillColor;
            this.borderColor = borderColor;
        }

        @Override
        public String getFillColor() { return fillColor; }
        @Override
        public String getBorderColor() { return borderColor; }

        @Override
        public double getPerimeter() { return 2 * (width + height); }
        @Override
        public double getArea() { return width * height; }
    }

    // Треугольник (используем формулу Герона)
    static class Triangle implements Shape {
        double a, b, c; // стороны
        String fillColor;
        String borderColor;

        public Triangle(double a, double b, double c, String fillColor, String borderColor) {
            this.a = a;
            this.b = b;
            this.c = c;
            this.fillColor = fillColor;
            this.borderColor = borderColor;
        }

        @Override
        public String getFillColor() { return fillColor; }
        @Override
        public String getBorderColor() { return borderColor; }

        @Override
        public double getPerimeter() { return a + b + c; }
        @Override
        public double getArea() {
            double p = getPerimeter() / 2; // полупериметр
            return Math.sqrt(p * (p - a) * (p - b) * (p - c));
        }
    }

    // ==========================================
    // ГЛАВНЫЙ МЕТОД ДЛЯ ЗАПУСКА ЗАДАНИЯ 2
    // ==========================================
    public static void main(String[] args) {
        System.out.println("========== ЗАДАНИЕ 2: ФИГУРЫ ==========");

        // Создаем фигуры (параметры: размеры + цвет заливки + цвет границы)
        Shape circle = new Circle(5, "Красный", "Черный");
        Shape rectangle = new Rectangle(4, 6, "Синий", "Белый");
        Shape triangle = new Triangle(3, 4, 5, "Зеленый", "Желтый");

        // Выводим информацию о каждой фигуре
        circle.printInfo();
        rectangle.printInfo();
        triangle.printInfo();
    }
}