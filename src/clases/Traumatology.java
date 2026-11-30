package clases;

public class Traumatology extends Patients {
    protected String injuryZone;

    public Traumatology(String name, int age, Boolean allergy, String injuryZone) {
        super(name, age, allergy);
        this.injuryZone = injuryZone;
    }
    
    @Override
    public Others Copy() {
        return new Others(this.name, this.age, this.allergy, this.injuryZone);
    }
 }

