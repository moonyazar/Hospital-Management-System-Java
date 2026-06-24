public class OutPatient extends Patient {
    
    private String appoitmentDate , prescribtion;
    public OutPatient(String PersonID , String Name , int Age , String Contact , String AssignedDoctor, String appDate , String priscrbtion)
    {
        super(PersonID, Name, Age, Contact, AssignedDoctor);
        this.appoitmentDate=appDate;
        this.prescribtion=priscrbtion;

    }

    public String getAppDate()
    {
        return appoitmentDate;
    }
    public String getPrescribtion()
    {
        return prescribtion;
    }

    public String DisplayDetails()
    {
         return ("PersonId " + getID() +"\nName " + getName() + "\nAge " + getAge() + "\nContact "+ getContact()  + "\nAssigned Doctor "+ getAssignedDoctor()+ "\nAppointment Date" + getAppDate() + "\nPrescribtion " + getPrescribtion());
    }
}
