// Encapsulation Example
class student {
    // private variables (hidden data)
    private String name;
    private int age;

    // getter for name
    public String getName() {
        return name;
    }

    // setter for name
    public void setName(String name) {
        this.name = name;
    }

    // getter for age
    public int getAge() {
        return age;
    }

    // setter for age with condition
    public void setAge(int age) {
        if (age > 0) {   // validation
            this.age = age;
        } else {
            System.out.println("Age must be positive!");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Student s = new Student();

        // setting values using setters
        s.setName("Jai");
        s.setAge(20);

        // getting values using getters
        System.out.println("Name: " + s.getName());
        System.out.println("Age: " + s.getAge());
    }
}

