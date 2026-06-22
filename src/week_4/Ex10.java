package week_4;

abstract class Animal {
    protected String name;

    Animal(String name) {
        this.name = name;
    }

    abstract void makeSound();

    void sleep() {
        System.out.println("Animal is sleeping");
    }
}

class Dog extends Animal {
    Dog(String name) {
        super(name);
    }

    void makeSound() {
        System.out.println("Dog barks");
    }
}

class Cat extends Animal {
    Cat(String name) {
        super(name);
    }

    void makeSound() {
        System.out.println("Cat meows");
    }
}

public class Ex10 {
    public static void main(String[] args) {
        Dog d = new Dog("Sasha");
        Cat c = new Cat("Jessy");

        Animal a1 = d;
        Animal a2 = c;

        a1.makeSound();
        a1.sleep();
        a2.makeSound();
        a2.sleep();
    }
}