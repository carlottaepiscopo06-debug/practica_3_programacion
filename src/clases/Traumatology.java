package clases;

public class Traumatology extends Patients {
    protected String injuryZone;

    public Traumatology(String name, int age, Boolean allergy, String injuryZone) {
        super(name, age, allergy);
        this.injuryZone = injuryZone;
    }// costructor for the patience of that subcalss
    
    @Override
    public Traumatology Copy() {
        return new Traumatology(this.name, this.age, this.allergy, this.injuryZone);
    }// it override the method of the mother class to create a copy of the object
 }

