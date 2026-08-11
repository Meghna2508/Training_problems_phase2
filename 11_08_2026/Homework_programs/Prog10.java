class Animal {
    void eat() {
        System.out.println("Animal eats");
    }
}

class Dog extends Animal {
    void run() {
        System.out.println("Dog runs");
    }
}

public class Prog10{
    public static void main(String[] args) {

        Animal a = new Dog();

        if (a instanceof Dog) {
            Dog d = (Dog) a;
            d.run();
        }
    }
}