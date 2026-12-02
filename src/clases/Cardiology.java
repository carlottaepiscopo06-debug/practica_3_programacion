package clases;


public class Cardiology extends Patients {
    protected Double minutesSinceSymptoms;

    public Cardiology(String name, int age, Boolean allergy, Double minutesSinceSymptoms) {
        super(name, age, allergy);
        this.minutesSinceSymptoms = minutesSinceSymptoms;
    }

    public Double getMinutesSinceSymptoms() {
        return minutesSinceSymptoms;
    }

    @Override 
    public Double calculateUrgencyLevel() {
        Double UrgencyLevel = super.calculateUrgencyLevel() + (minutesSinceSymptoms / 5.0) * 0.1;
        return UrgencyLevel;
    }

    @Override 
    public Cardiology Copy() {
        return new Cardiology(this.name, this.age, this.allergy, this.minutesSinceSymptoms);
    }

}
