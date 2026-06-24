import java.util.ArrayList;
public class Hospital {
    private String HospitalName , Location ;
    private ArrayList<MedicalStaff> StaffList;
    private ArrayList<Patient> PatientList;
    private ArrayList<Bill> BillList;
    public Hospital(String Name , String Location)
    {
        this.HospitalName=Name;
        this.Location=Location;
        BillList = new ArrayList<>();
        PatientList= new ArrayList<>();
        StaffList = new ArrayList<>();
    }
    public String getHosName()
    {
        return HospitalName;
    }
    public String getLocation()
    {
        return Location;
    }
    public ArrayList<Bill> getBList()
    {
        return BillList;
    }
    public ArrayList<Patient> getPList()
    {
        return PatientList;
    }
    public ArrayList<MedicalStaff> getSList()
    {
        return StaffList;
        
    }

    // Staff Methods

    public void addstaff(MedicalStaff s)
    {
        for(MedicalStaff existing : StaffList)
        {
            if (existing.getID().equalsIgnoreCase(s.getID())) {
                throw new IllegalArgumentException("Staff ID Already Exists !");
            }
            
        }
        StaffList.add(s);
    }

    public boolean removestaff(String id)
    {
        return StaffList.removeIf(s->s.getID().equalsIgnoreCase(id));
    }

    public MedicalStaff searchstaff(String id)
    {
        for(MedicalStaff s : StaffList)
        {
            if (s.getID().equalsIgnoreCase(id)) {
                return s;
            }
            
        }
        return null;
    }



    // Patient Methods

    public void addpatient(Patient p)
    {
        for(Patient existing : PatientList)
        {
            if (existing.getID().equalsIgnoreCase(p.getID())) {
                throw new IllegalArgumentException("Patient ID already exixts!");
            }
        }
        PatientList.add(p);
    }

    public boolean removepatient(String id)
    {
        return PatientList.removeIf(p->p.getID().equalsIgnoreCase(id));
    }

    public Patient searchPatient(String id)
    {
        for (Patient  p : PatientList) {
            if (p.getID().equalsIgnoreCase(id)) {
                return p;
            }

        }
        return null;
    }
    
    // Billing Methods 

    public void addbill(Bill b)
    {
        BillList.add(b);
    }

}
