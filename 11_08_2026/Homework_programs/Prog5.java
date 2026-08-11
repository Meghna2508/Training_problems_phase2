class Animal {
    void eat() {
        System.out.println("Animal eats");
    }
}
class Dog extends Animal {
    void bark() {
        System.out.println("Dog barks");
    }
}
class Cat extends Animal {
    void meow() {
        System.out.println("Cat meows");
    }
}
class Cow extends Animal {
    void moo() {
        System.out.println("Cow moos");
    }
}
public class Prog5 {
    public static void Prog5(String[] args) {
        Dog d = new Dog();
        d.eat();
        d.bark();
        Cat c = new Cat();
        c.eat();
        c.meow();
        Cow cow = new Cow();
        cow.eat();
        cow.moo();
    }
}
