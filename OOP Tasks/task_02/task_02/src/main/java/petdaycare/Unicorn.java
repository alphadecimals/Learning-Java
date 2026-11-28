package petdaycare;

//Modify the code below
public class Unicorn extends Pet {
private int glitterLevel;

    public Unicorn(String name, int age, double baseFee, int glitterLevel){
        super(name, age, baseFee);
        if (glitterLevel>0 && glitterLevel <=5){
            this.glitterLevel = glitterLevel;
        }
        
    }

    @Override 
    public double calculateDailyCost(){
        return this.getBaseFee() + (this.glitterLevel * 30);
    }

    @Override 
    public void makeSound(){
        System.out.println("...");
    }

}
