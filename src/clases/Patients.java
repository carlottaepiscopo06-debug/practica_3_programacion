package clases;
//Represents a general patient arriving at the hospital emergency room.

import java.io.Serializable;

public abstract class Patients implements Serializable {
    protected static final long serialVersionUID = 1L;
    protected String name;
    protected int age;
    protected boolean allergy;
    protected double UrgencyLevel;

//we are declared the class as a public to have access from the other classes, and declaed the attributes as protected to have access from the subclases(son calsses) without being public 
    public Patients(String name, int age, Boolean allergy) {
        this.name = name;
        this.age = age;
        this.allergy = allergy;
        //we declared the constructor to initialize the attributes of  a new object, this identify the current object
    }

    /**
     * Getters and Setters for the attributes of the class
     * @param name the name of the patient
     * @param age the age of the patient
     * @param allergy whether the patient has allergies
     */

    public String getName() {
        return name;
    }// it is a getter to have acces to the name and return the value 

    public void setName(String name) {
        this.name = name;
    }// it is a setter to set or modify the value of the name 

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Boolean getAllergy() {
        return allergy;
    }

    public void setAllergy(Boolean allergy) {
        this.allergy = allergy;
    }

 public Double calculateUrgencyLevel() {
        UrgencyLevel = age / 20.0;
        return UrgencyLevel;
    }// it is a method to calculate the urgency level of the patient, it is calculated from the age of the patient, and return the value of the urgency level

    public Double AddPoints(Double points) {
        UrgencyLevel += points;
        return UrgencyLevel;
    }// it is a method to add points to the urgency level, it is used in the subclases to modify the urgency level, and return the value of the urgency level

    public Double getUrgencyLevel() {
        return UrgencyLevel;
    }// it is a getter to have acces to the urgency level and return the value

    public void setUrgencyLevel(Double UrgencyLevel) {
        this.UrgencyLevel = UrgencyLevel;
    }// it is a setter to set or modify the value of the urgency level

    public abstract Patients Copy();
   
}
