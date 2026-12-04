package clases;
// it rappresent a patience of the cardiology departement,the class is a subclass of patience class

public class Cardiology extends Patients {
    protected Double minutesSinceSymptoms;

    public Cardiology(String name, int age, Boolean allergy, Double minutesSinceSymptoms) {
        super(name, age, allergy);
        this.minutesSinceSymptoms = minutesSinceSymptoms;
    }// costructor for the patience of that subcalss

    public Double getMinutesSinceSymptoms() {
        return minutesSinceSymptoms;
    }// it is a getter to have acces to the minutesSinceSymptoms and return the value

    @Override 
    public Double calculateUrgencyLevel() {
        Double UrgencyLevel = super.calculateUrgencyLevel() + (minutesSinceSymptoms / 5.0) * 0.1;
        return UrgencyLevel;
    }//it override the method of the mother class to calculate the urgency level

    @Override 
    public Cardiology Copy() {
        return new Cardiology(this.name, this.age, this.allergy, this.minutesSinceSymptoms);
    }// it override the method of the mother class to create a copy of the object

}
