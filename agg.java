class Address {
    String city;

    Address(String city) {
        this.city = city;
    }
}

class Student {
    String name;
    Address address;

    Student(String name, Address address) {
        this.name = name;
        this.address = address;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("City: " + address.city);
    }
}

public class AggregationExample {
    public static void main(String[] args) {

        Address a1 = new Address("Chennai");
        Student s1 = new Student("Swetha", a1);

        s1.display();
    }
}