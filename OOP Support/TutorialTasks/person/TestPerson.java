public class TestPerson {
    public static void main(String[] args) {
        Person person1 = new Person("John", "Doe", 25, "john@example.com");
        Person person2 = new Person("Jane", "Smith", 30, "jane@example.com");

        person1.introduce();
        person1.haveBirthday();
        person1.sendEmail("Hello!");

        person2.introduce();
    }
}

