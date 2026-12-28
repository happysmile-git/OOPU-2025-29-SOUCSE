// Practical 18: Demonstrate the concept of interface
interface AnimalSound {
    void makeSound();
}

class Lion implements AnimalSound {
    public void makeSound() {
        System.out.println("Lion roars");
    }
}

class Cat implements AnimalSound {
    public void makeSound() {
        System.out.println("Cat meows");
    }
}

public class p18 {
    public static void main(String[] args) {
        AnimalSound a1 = new Lion();
        AnimalSound a2 = new Cat();

        a1.makeSound();
        a2.makeSound();
    }
}
