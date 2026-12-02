package vehiclerental;

public abstract class Person {
    protected String name;
    protected int age;
    protected String contactNumber;

    public Person(String name, int age, String contactNumber) {
        this.name = name;
        this.age = age;
        this.contactNumber = contactNumber;
    }

    public void updateContact(String contact) {
        this.contactNumber = contact;
    }

    public abstract void displayDetails();
    public abstract String getRole();
}
