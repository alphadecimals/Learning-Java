package com.university.aliendefense;

/**
 * RobotAlien - A mechanical alien invader.
 * 
 * Robot aliens are powered by batteries. Their defensive shields are powered
 * by their battery, so when the battery is low, they take more damage.
 * 
 * Damage calculation: actualDamage = baseDamage × (batteryPercentage / 100.0)
 */

 // Implement your solution below
public class RobotAlien implements Alien  {
    private String name;
    private int healthPoints;
    private double batteryPercentage;
    
    public RobotAlien(String name, int healthPoints, double batteryPercentage){
        if (batteryPercentage >= 0 && batteryPercentage <=100){
            this.batteryPercentage = batteryPercentage;
        }
        else{
            throw new IllegalArgumentException("This ain't allowed.");
        }
        this.name = name;
        this.healthPoints = healthPoints;
    }
    
    @Override 
    public void takeDamage(int damage){
        double actualDamage = damage * (batteryPercentage/100);
        this.healthPoints = (int) (this.healthPoints - actualDamage);
        if (this.healthPoints <0){
            this.healthPoints = 0;
        };
    }

    @Override 
    public boolean isDefeated(){
        if (this.healthPoints <=0){
            return true;
        }
        else{
            return false;
        }
    }

    @Override 
    public String getStatus(){
        return ("RobotAlien Name:" + name + "HP: " + healthPoints + "Battery Percentage: " + batteryPercentage);
    }


    @Override
    public int getHealthPoints(){
        return this.healthPoints;
    }
    
    @Override 
    public String getName() {
        return name;
    }

    public double getBatteryPercentage() {
        return this.batteryPercentage;
    }
}
