class Animal {

    void eat() {
        System.out.println("Animal eats");
    }

    void sound() {
        System.out.println("Animal sound");
    }
}

class Dog extends Animal {

    @Override
    void sound() {
        System.out.println("Dog barks");
    }

    void run() {
        System.out.println("Dog runs");
    }
}

public class Prog9{
    public static void main(String[] args) {

        Animal a = new Dog();

        a.eat();
        a.sound();

    }
}