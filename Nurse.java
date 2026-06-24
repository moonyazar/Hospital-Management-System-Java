public class Nurse extends MedicalStaff {
    private String Shift ;
    private String WardNo;
    public Nurse(String PersonID , String Name , int Age , String Contact , String Speciliazation , String Shift , String WardNo)
    {
        super(PersonID, Name, Age, Contact, Speciliazation);
        this.Shift=Shift;
        this.WardNo=WardNo;
    }

    public String getShift()
    {
        return Shift;
    }
    public String getWardNo()
    {
        return WardNo;
    }
    public String DisplayDetails()
    {
         return ("PersonId " + getID() +"\nName " + getName() + "\nAge " + getAge() + "\nContact "+ getContact() + "\nSpeciliazation " + getSpecilization() + "\nShift " + Shift + "\nWardNo " + WardNo) ;
    }
}
