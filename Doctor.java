public class Doctor extends MedicalStaff {

    private String Experience;
    private boolean avalibiltiy ;
     public Doctor(String PersonID , String Name , int Age , String Contact , String Speciliazation , boolean avalibiltiy , String Experience)
     {
        super(PersonID, Name, Age, Contact, Speciliazation);
        this.Experience=Experience;
        this.avalibiltiy=avalibiltiy;
     }

     public boolean getAvalibilty()
     {
        return avalibiltiy;
     }

     public String getExprience()
     {
        return Experience;
     }

     public String DisplayDetails()
     {
         return ("PersonId " + getID() +"\nName " + getName() + "\nAge " + getAge() + "\nContact "+ getContact() + "\nSpeciliazation " + getSpecilization() + "\nExperince " + Experience + "\nAvalibilty " + avalibiltiy);
}
     }