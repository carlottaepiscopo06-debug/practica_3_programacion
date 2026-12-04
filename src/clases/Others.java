package clases;

public class Others extends Patients {
    protected String Symptoms;

    public Others(String name, int age, Boolean allergy, String Symptoms) {
        super(name, age, allergy);
        this.Symptoms = Symptoms;
    }// costructor for the patience of that subcalss

    public String toString() {
        return "symptoms: " + Symptoms;
    }//tooString method to return the symptoms of the patient
    
    @Override 
    public Others Copy() {
        return new Others(this.name, this.age, this.allergy, this.Symptoms);
    }// it override the method of the mother class to create a copy of the object
}
