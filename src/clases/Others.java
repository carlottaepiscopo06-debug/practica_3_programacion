package clases;

public class Others extends Patients {
    protected String Symptoms;

    public Others(String name, int age, Boolean allergy, String Symptoms) {
        super(name, age, allergy);
        this.Symptoms = Symptoms;
    }

    public String toString() {
        return "symptoms: " + Symptoms;
    }
    
    @Override 
    public Others Copy() {
        return new Others(this.name, this.age, this.allergy, this.Symptoms);
    }
}
