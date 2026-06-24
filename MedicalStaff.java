abstract public class MedicalStaff extends Person {
    private String Specilization;

    public MedicalStaff(String PersonID , String Name , int Age , String Contact , String Specilization)
    {
        super(PersonID, Name, Contact, Age);
        this.Specilization=Specilization;
    }
    public String getSpecilization()
    {
        return Specilization;
    }

    public String DisplayDetails()
        {
        return ("PersonId " + getID() +"\nName " + getName() + "\nAge " + getAge() + "\nContact "+ getContact() + "\nSpeciliazation " + Specilization);
}
    
}
