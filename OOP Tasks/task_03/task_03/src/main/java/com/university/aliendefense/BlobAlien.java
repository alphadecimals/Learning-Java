package com.university.aliendefense;

/**
 * BlobAlien - A gelatinous alien creature.
 * 
 * Blob aliens are squishy creatures whose "gooiness factor" determines
 * how much damage they absorb when attacked. Higher gooiness means
 * the blob spreads the impact across its gelatinous body, taking more damage.
 * 
 * Damage calculation: actualDamage = baseDamage × gooinessFactor
 */

 // Implement your solution below
public class BlobAlien implements Alien {
    private String name;
    private int healthPoints;
    private double gooinessFactor;

    public BlobAlien(String name, int healthPoints, double gooinessFactor){
        if (gooinessFactor >= 0.5 && gooinessFactor <=2){
            this.gooinessFactor = gooinessFactor;
        }
        else{
            throw new IllegalArgumentException("This ain't allowed.");
        }
        this.name = name;
        this.healthPoints = healthPoints;
    }

    @Override 
    public void takeDamage(int damage){
        double actualDamage = damage * gooinessFactor;

        this.healthPoints = (int) (this.healthPoints - actualDamage);
        if (this.healthPoints <0){
            this.healthPoints = 0;
        } ;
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
    public int getHealthPoints(){
        return this.healthPoints;
    }

    public String getName() {
        return name;
    }
    @Override 
    public String getStatus(){
        return ("BlobAlien Name:" + name + "HP: " + healthPoints + "Gooiness Factor: " + gooinessFactor);
    }

    public double getGooinessFactor() {
        return this.gooinessFactor;
    }

    
}
