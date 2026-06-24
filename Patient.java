public class Patient extends Person {
    private String AssignedDoctor;
    public Patient(String PersonID , String Name , int Age , String Contact , String AssignedDoctor)
    {
        super(PersonID, Name, Contact, Age);
        this.AssignedDoctor=AssignedDoctor;
    }

    public String getAssignedDoctor()
    {
        return AssignedDoctor;
    }

    public String DisplayDetails()
    {
        return ("PersonId " + getID() +"\nName " + getName() + "\nAge " + getAge() + "\nContact "+ getContact()  + "\nAssigned Doctor "+ AssignedDoctor);
    }
}
