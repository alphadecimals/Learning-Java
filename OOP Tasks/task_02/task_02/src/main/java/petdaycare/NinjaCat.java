package petdaycare;

//Modify the code below
public class NinjaCat extends Pet {
    private int stealthLevel;

    public NinjaCat(String name, int age, double baseFee, int stealthLevel){
        super(name, age, baseFee);
        if (stealthLevel>0 && stealthLevel <=10){
            this.stealthLevel = stealthLevel;
        }
        
    }

    @Override 
    public double calculateDailyCost(){
        return this.getBaseFee() - (this.stealthLevel * 10);
    }

    @Override 
    public void makeSound(){
        System.out.println("...");
    }

}

