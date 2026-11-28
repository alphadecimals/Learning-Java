package com.ehu;

public class MarsSirenController {
    // [ INSERT YOUR CODE BELOW ]
    private static MarsSirenController instance;

    private boolean armed;
    private boolean sounding;
    private int volume;

    private MarsSirenController(){
        if (instance != null) {
            throw new IllegalStateException("Use getInstance() to access the singleton instance");
        }       
    }

    public static synchronized MarsSirenController getInstance(){
        if (instance == null){
            instance = new MarsSirenController();
        }
        return instance;
    }
    public boolean arm(){
        if (this.armed != true){
            this.armed = true;
            return true;
        } 
        else{
            return false;
        }
    }
    public boolean disarm(){
        if (this.armed == true){
            this.armed = false;
            this.sounding = false;
            return true;
        } 
        else{
            return false;
        }
    }

    public boolean isArmed(){
        if (this.armed == true){
            return true;
        }
        else{
            return false;
        }
    }

    public void setVolume(int db){
        if (db <=100 && db>=0){
            this.volume = db;
        }
        else{
            throw new IllegalArgumentException("This isn't allowed. Has to be within 0 or 100.");
        }
    }

    public int getVolume(){
        return this.volume;
    }

    public void sound(){ 
        if (this.armed == true){
            this.sounding = true;
        }
        else{
            throw new IllegalStateException("Can't do that, alarm must be alarmed first...");
        }
    }

    public void stop(){
        this.sounding = false;
    }

    public boolean isSounding(){
        if (this.sounding == true){
            return true;
        }
        else{
            return false;
        }
    }

    // [ DO NOT DELETE ] This is required and used by unit tests, if it is missing your tests will fail!
    void _resetForTests() {
        armed = false;
        sounding = false;
        volume = 0;
    }
}