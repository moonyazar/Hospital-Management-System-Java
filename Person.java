abstract public class Person
{
   private final String PersonID ;
   private String Name ;
    private String Contact ;
    private int Age;

    public Person(String PersonID , String Name , String Contact , int Age)
    {
        this.PersonID = PersonID;
        this.Age=Age;
        this.Contact=Contact;
        this.Name=Name;
    }   

    public String getContact()
    {
        return Contact;
    }
    
    public int getAge()
    {
        return Age;
    }

    
    public String getName()
    {
        return Name;
    }

    
    public String getID()
    {
        return PersonID;
    }

    abstract public String DisplayDetails();
    
    
}