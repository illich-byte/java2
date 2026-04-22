package org.example;

public class Human {

    private String name;
    private int age;

    public Human() {
        this.name = "Невідомо";
        this.age = 0;
    }

    public Human(String name) {
        this.name = name;
        this.age = 0;
    }

    public Human(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void sayHello() {
        System.out.println("Привіт!");
    }

    public void sayHello(String text) {
        System.out.println(text + ", мене звати " + name);
    }

    public void sayHello(String text, int repeat) {
        for (int i = 0; i < repeat; i++) {
            System.out.println(text + " від " + name);
        }
    }

    public void showInfo() {
        System.out.println("Ім'я: " + name + ", вік: " + age);
    }
}