public class Person {
    private String firstName;
    private String lastName;
    private int age;
    private String email;

    public Person(String firstName, String lastName, int age, String email){
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.email = email;
    }

    public void introduce(){
        System.out.println("Hello I am " + this.firstName + " " + this.lastName + ".");
    }

    public void haveBirthday(){
        this.age = this.age + 1;
        System.out.println("This person has just had their birthday, they are now " + this.age + ".");
    }

    public void sendEmail(String message){
        System.out.println("Sending to " + email + ": " + message);
    }


}


