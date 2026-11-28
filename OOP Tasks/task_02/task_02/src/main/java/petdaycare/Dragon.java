package petdaycare;

//Modify the code below
public class Dragon extends Pet{
    private int fireBreathIntensity;

    public Dragon(String name, int age, double baseFee, int fireBreathIntensity){
        super(name, age, baseFee);
        if (fireBreathIntensity>0 && fireBreathIntensity <=10){
            this.fireBreathIntensity = fireBreathIntensity;
        }
        
    }

    @Override 
    public double calculateDailyCost(){
        return this.getBaseFee() +(this.fireBreathIntensity * 50);
    }

    @Override 
    public void makeSound(){
        System.out.println("ROAAAAR! 🔥");
    }

}