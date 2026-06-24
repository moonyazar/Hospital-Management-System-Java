public class InPatient extends Patient {
    private String addmissionDate , WardNumber ;
    public InPatient(String PersonID , String Name , int Age , String Contact , String AssignedDoctor, String addmissionDate , String WardNumber)
    {
        super(PersonID, Name, Age, Contact, AssignedDoctor);
        this.addmissionDate=addmissionDate;
        this.WardNumber=WardNumber;

    }

    public String getAddDate()
    {
        return addmissionDate;
    }
    public String getWardno()
    {
        return WardNumber;
    }

    public String DisplayDetails()
    {
         return ("PersonId " + getID() +"\nName " + getName() + "\nAge " + getAge() + "\nContact "+ getContact()  + "\nAssigned Doctor "+ getAssignedDoctor()+ "\nAddmission Date" + getAddDate() + "\nWard Number " + getWardno());
    }
}
