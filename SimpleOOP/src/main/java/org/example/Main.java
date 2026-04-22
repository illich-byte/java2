package org.example;

public class Main {
    public static void main(String[] args) {

        var bobic = new Dog();
        bobic.eat();

        Animal animal = new Dog("Бобік", 3, "Вовчарка Німецька");
        animal.eat();

        if (animal instanceof Dog dog) {
            dog.bark();
        }

        System.out.println("Кількість створених об'єктів " + Animal.getCounter());
        System.out.println("Максимальний вік " + Animal.MAX_AGE);

        animal.eatBear();

        IAnimal.helloMyFriends();

        Object obj1 = new Object();
        Object obj2 = new Object();
        Object obj3 = new Object();

        obj1 = null;
        obj2 = new Object();
        obj3 = obj2;

        System.gc();

        Human h1 = new Human();
        Human h2 = new Human("Ілля");
        Human h3 = new Human("Олег", 15);

        h1.sayHello();
        h2.sayHello("Вітаю");
        h3.sayHello("Привіт", 2);

        h1.showInfo();
        h2.showInfo();
        h3.showInfo();
    }
}