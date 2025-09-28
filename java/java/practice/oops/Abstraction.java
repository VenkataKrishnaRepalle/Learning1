package java.practice.oops;

public class Abstraction {
    public static abstract class Animal {
        abstract void makeSound();

        void sleep() {
            System.out.println("Zzz...");
        }
    }
    public static class Dog extends Animal { // Concrete subclass
        @Override
        void makeSound() {
            System.out.println("Bark");
        }

        void sleep() {
            System.out.println("Dog is sleeping");
        }

        void sleep1() {
            System.out.println("Dog is sleeping1");
        }
    }

    public interface Bird {
        void fly();
        default void sleep() {
            System.out.println("Bird is sleeping");
        }

        static void info() {
            System.out.println("Birds are feathered vertebrates.");
        }
    }

    public static class Sparrow implements Bird {
        @Override
        public void fly() {
            System.out.println("Sparrow is flying");
        }

        @Override
        public void sleep() {
            System.out.println("Sparrow is sleeping");
        }

//        Not possible to overide static method
//        @Override
//        public void info() {
//            System.out.println("Sparrows are small birds.");
//        }
    }

    public class Penguin implements Bird {
        @Override
        public void fly() {
            System.out.println("Penguins can't fly");
        }
    }

    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.makeSound();
        dog.sleep();
        dog.sleep1();

        Animal animal = new Dog();
        animal.makeSound();
        animal.sleep();
        // animal.sleep1(); // Not accessible

//        You can instantiate a subclass:
        Animal animal1 = new Dog(); // Allowed
        Dog dog1 = new Dog();       // Allowed

//        But cannot instantiate the abstract class itself:
//        Animal animal2 = new Animal(); // Not allowed
//        Dog dog22 = new Animal();      // Not allowed

        Sparrow sparrow = new Sparrow();
        sparrow.fly();
        sparrow.sleep();

        Bird bird = new Sparrow();
        bird.fly();
        bird.sleep();
        Bird.info();

    }

}
