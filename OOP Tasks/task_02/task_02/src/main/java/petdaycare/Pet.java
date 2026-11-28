package petdaycare;

//Modify the code below
public abstract class Pet{
    private String name;
    private int age;
    private double baseFee;

    public Pet(String name, int age, double baseFee){
        this.name = name;
        this.age = age;
        this.baseFee = baseFee;
    }

    

    public double getBaseFee() {
        return this.baseFee;
    }

    public abstract double calculateDailyCost();
    
    public abstract void makeSound();

    public void displayInfo(){
        System.out.println("Name: " + this.name);
        System.out.println("Age: " + this.age);
        System.out.println("Base Fee: " + this.baseFee);
    }
}