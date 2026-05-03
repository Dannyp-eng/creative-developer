// Base Class (Superclass)
// this project is about my future goal of being a creative developer, which is basically doing most of development works rather than just focusing on one area of development.

class Developer {
    protected String name;
    protected int experience;

    // Constructor
    public Developer(String name, int experience) {
        this.name = name;
        this.experience = experience;
    }

    // Method
    public void work() {
        System.out.println(name + " is writing generic code.");
    }

    // Final method (cannot be overridden)
    public final void displayRole() {
        System.out.println("Role: Developer");
    }

    // Static method (for method hiding)
    public static void info() {
        System.out.println("Developers build software systems.");
    }
}


// Single Inheritance

class WebDeveloper extends Developer {

    private String framework;

    public WebDeveloper(String name, int experience, String framework) {
        super(name, experience); // super() constructor call
        this.framework = framework; // this keyword
    }

    // Method Overriding
    @Override
    public void work() {
        super.work(); // calling parent method
        System.out.println(name + " builds websites using " + framework);
    }

    // Method Hiding (static)
    public static void info() {
        System.out.println("Web Developers build web apps.");
    }
}


// Multilevel Inheritance
// Developer -> SoftwareDeveloper -> AppDeveloper
class SoftwareDeveloper extends Developer {

    public SoftwareDeveloper(String name, int experience) {
        super(name, experience);
    }

    public void debug() {
        System.out.println(name + " is debugging software.");
    }
}

class AppDeveloper extends SoftwareDeveloper {

    private String platform;

    public AppDeveloper(String name, int experience, String platform) {
        super(name, experience);
        this.platform = platform;
    }

    @Override
    public void work() {
        System.out.println(name + " builds mobile apps for " + platform);
    }
}


// Hierarchical Inheritance

class IoTDeveloper extends Developer {

    public IoTDeveloper(String name, int experience) {
        super(name, experience);
    }

    @Override
    public void work() {
        System.out.println(name + " develops IoT smart devices.");
    }
}

// Final Class (cannot be extended)
final class InternDeveloper extends Developer {

    public InternDeveloper(String name, int experience) {
        super(name, experience);
    }

    @Override
    public void work() {
        System.out.println(name + " is learning and assisting senior developers.");
    }
}
// MAIN CLASS
public class creativedeveloper{
    public static void main(String[] args) {

        // Implicit super() happens inside constructors

        Developer dev = new Developer("Beki", 5);
        dev.work();
        dev.displayRole();
        Developer.info();

        System.out.println("\n--- Web Developer ---");
        WebDeveloper web = new WebDeveloper("danny", 3, "React");
        web.work();
        WebDeveloper.info();

        System.out.println("\n--- App Developer ---");
        AppDeveloper app = new AppDeveloper("John", 4, "Android");
        app.work();
        app.debug();

        System.out.println("\n--- IoT Developer ---");
        IoTDeveloper iot = new IoTDeveloper("Genet", 2);
        iot.work();

        System.out.println("\n--- Intern Developer (final class) ---");
        InternDeveloper intern = new InternDeveloper("Biruh", 1);
        intern.work();

        //  polymorphism
        Developer poly = new WebDeveloper("Mike", 6, "Vue");
        poly.work();
    }
}