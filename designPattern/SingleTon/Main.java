// Singleton Design Pattern example
class Singleton {
    // 1. Create only one object of this class
    private static Singleton instance = new Singleton();

    // 2. Make the constructor private so no other class can call new Singleton()
    private Singleton() {
        System.out.println("Singleton object created.");
    }

    // 3. Return the same object whenever getInstance() is called
    public static Singleton getInstance() {
        return instance;
    }

    public void showMessage() {
        System.out.println("Hello! This is the only Singleton instance.");
    }
}

public class Main {
    public static void main(String[] args) {
        Singleton firstObject = Singleton.getInstance();
        Singleton secondObject = Singleton.getInstance();

        firstObject.showMessage();

        // Both variables refer to the exact same object
        if (firstObject == secondObject) {
            System.out.println("Both variables contain the same Singleton object.");
        } else {
            System.out.println("Different objects were created.");
        }
    }
}