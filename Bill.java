public class Bill {
    private String billId , patientId , patientName ;
    private double CounsaltantFee , medicineFee ,roomfee , TotalBill ;

    public Bill(String billId ,String  patientId , String patientName , double CounsaltantFee ,  double medicineFee , double roomfee  )
    {
        this.CounsaltantFee=CounsaltantFee;
        
        this.billId=billId;
        this.medicineFee=medicineFee;
        this.patientId=patientId;
        this.patientName=patientName;
        this.roomfee=roomfee;

        this.TotalBill=roomfee+ medicineFee + CounsaltantFee ;
    }

    public double getRoomfee()
    {
        return roomfee;
    }

    
    public String getPatientName()
    {
        return patientName; 
    }

    
    public String getPatientID()
    {
        return  patientId;
    }

    
    public String getBillID()
    {
        return billId;
    }
    public double getConsultantFee()
    {
        return CounsaltantFee;
    }
    public double gettotalbill()
    {
        return TotalBill;
    }public double getmedcineFee()
    {
        return medicineFee;
    }

    public String DiaplayBill()
    {
        return ("Bill ID " + billId + "\nPatient Id " + patientId + "\nPatient Name " + patientName + "\nConsultant Fee "+ CounsaltantFee + "\nMedicine Fee" + medicineFee + "\nRoom Fee "+roomfee + "\nTotal Bill " + TotalBill);
     }

}
