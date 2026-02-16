class Person {
    public String name;
    protected int age;
    private String ssn;
    String address;

    Person(String name, int age, String ssn, String address) {
        this.name = name;
        this.age = age;
        this.ssn = ssn;
        this.address = address;
    }
}

public class Mainclass {
    public static void main(String[] args) {
        Person person = new Person("Juan", 18, "123123", "Bentonville");
        System.out.println(person.name);
        System.out.println(person.age);
        System.out.println(person.address);
    }
}
