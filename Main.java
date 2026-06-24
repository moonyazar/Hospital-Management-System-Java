import javax.swing.*;
import java.awt.*;
public class Main {
    public static void main(String[] args) {
        
        Hospital hospital = new Hospital("City Hospital", "Peshawar");

        ImageIcon image = new ImageIcon("temp.png");
        JFrame frame   = new JFrame("Hospital Managment System");
        frame.setIconImage(image.getImage());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //frame.setLocationRelativeTo(null);


        JTabbedPane tabess = new JTabbedPane();
        tabess.addTab("Staff", null);
        tabess.addTab("Patients ",null);
        tabess.addTab("Billing", null);
        tabess.setFont(new Font("MV boli" , Font.BOLD , 11));
        tabess.setBackground(Color.LIGHT_GRAY);

        JPanel Spanel = new JPanel();
        Spanel.setLayout(new BorderLayout());
        
       
        JPanel  SInPanel = new JPanel();
        SInPanel.setLayout(new GridLayout(8 , 2, 5 , 5));
        SInPanel.setBorder(BorderFactory.createTitledBorder("Staff Details"));
       
        
        JComboBox<String> SBox = new JComboBox<>(new String[]{"Doctor"  , "Nurse"});
        SBox.setFont(new Font("MV boli" , Font.BOLD , 11));

        JTextField SID = new JTextField();
        SID.setFont(new Font("MV boli" , Font.BOLD , 11));
        JTextField SName = new JTextField();
        SName.setFont(new Font("MV boli" , Font.BOLD , 11));
        JTextField SAge = new JTextField();
        SAge.setFont(new Font("MV boli" , Font.BOLD , 11));
        JTextField SContact= new JTextField();
        SContact.setFont(new Font("MV boli" , Font.BOLD , 11));
        JTextField SSpec = new JTextField();
        SSpec.setFont(new Font("MV boli" , Font.BOLD , 11));
        JLabel SExtra1L = new JLabel("Experience :");
        JTextField SExtra1 = new JTextField();
        SExtra1.setFont(new Font("MV boli" , Font.BOLD , 11));
        JLabel SExtra2L = new JLabel("Avalibility :");
        JTextField SExtra2 = new JTextField();
        SExtra2.setFont(new Font("MV boli" , Font.BOLD , 11));


        SInPanel.add(new JLabel("Staff Type :")); SInPanel.add(SBox);
        SInPanel.add(new JLabel("ID :")); SInPanel.add(SID);
        SInPanel.add(new JLabel("Name :")); SInPanel.add(SName);
        SInPanel.add(new JLabel("Age :")); SInPanel.add(SAge);
        SInPanel.add(new JLabel("Contact :")); SInPanel.add(SContact);
        SInPanel.add(new JLabel("Specilization :")); SInPanel.add(SSpec);
        SInPanel.add(SExtra1L); SInPanel.add(SExtra1);
        SInPanel.add(SExtra2L); SInPanel.add(SExtra2);


        SBox.addActionListener(e->
            {
                String Selected = (String) SBox.getSelectedItem();
                
                 if (Selected.equals("Nurse")) {
                    SExtra1L.setText("Shift :");
                    SExtra2L.setText("Ward Number :");
                }
                else if (Selected.equals("Doctor")) {
                    SExtra1L.setText("Experience :");
                    SExtra2L.setText("Avalibility :");

                }
            }
        );


        JPanel SbtnPanel = new JPanel();
        SbtnPanel.setLayout(new FlowLayout());

        JButton SAddbtn = new JButton("Add Staff");
        SAddbtn.setFont(new Font("MV boli" , Font.BOLD , 11));
        SAddbtn.setBackground(Color.LIGHT_GRAY);
        JButton SRemovebtn = new JButton("Remove Staff");
        SRemovebtn.setBackground(Color.LIGHT_GRAY);
        SRemovebtn.setFont(new Font("MV boli" , Font.BOLD , 11));
        JButton SSearchbtn = new JButton("Search Staff");
        SSearchbtn.setBackground(Color.LIGHT_GRAY);
        SSearchbtn.setFont(new Font("MV boli" , Font.BOLD , 11));
        JButton SDisplaybtn = new JButton("Display All");
        SDisplaybtn.setFont(new Font("MV boli" , Font.BOLD , 11));
        SDisplaybtn.setBackground(Color.LIGHT_GRAY);

        SbtnPanel.add(SAddbtn);
        SbtnPanel.add(SRemovebtn);
        SbtnPanel.add(SSearchbtn);
        SbtnPanel.add(SDisplaybtn);

        

        JTextArea SOutput = new JTextArea(8 , 50);
        SOutput.setEditable(false);
        SOutput.setFont(new Font("MV boli" , Font.BOLD , 11));
        SOutput.setBackground(Color.lightGray);
        JScrollPane SScroll = new JScrollPane(SOutput);
        SScroll.setBorder(BorderFactory.createTitledBorder("Output"));




        SAddbtn.addActionListener(e->
            {
                String id = SID.getText().trim() , name = SName.getText().trim() , agestr = SAge.getText().trim() ;
                String contact = SContact.getText().trim() , SSPEC = SSpec.getText().trim() ;
                String Sextra1 = SExtra1.getText().trim() , Sextra2 = SExtra2.getText().trim();

                if (id.isEmpty() || name.isEmpty() || agestr.isEmpty() || contact.isEmpty() || SSPEC.isEmpty() || Sextra1.isEmpty() || Sextra2.isEmpty()) {
                    SOutput.setText("Errorr:  All Fields must be filled!");
                    return ;
                }

                int age = Integer.parseInt(agestr);
                String type = (String) SBox.getSelectedItem();

                MedicalStaff staff = null;
                 if (type.equals("Doctor")) {
                    boolean Avalibility = Boolean.parseBoolean(Sextra2);
                    staff = new Doctor(id, name, age, contact, SSPEC, Avalibility, Sextra1);
                 }
                 else
                 {
                    staff = new Nurse(id, name, age, contact, SSPEC, Sextra1, Sextra2 );
                 }

                 try{
                    hospital.addstaff(staff);
                    SOutput.setText("SUCSSESS :" + name + " Added!");
                    SID.setText("");
                    SName.setText("");
                    SAge.setText("");
                    SContact.setText("");
                    SSpec.setText("");
                    SExtra1.setText("");
                    SExtra2.setText("");
                
                 }catch(IllegalArgumentException ex)
                 {
                 SOutput.setText("Errorr :" + ex.getMessage());
                 }
            }
        );

        SRemovebtn.addActionListener(e->
            {
                String removeId = JOptionPane.showInputDialog(frame ,"Enter Staff Id to Remove :" , "tittle" , JOptionPane.ERROR_MESSAGE);
                if (removeId==null || removeId.trim().isEmpty()) {
                    SOutput.setText("Error: Enter a Valid Id");
                    return ;
                }
                boolean removed = hospital.removestaff(removeId.trim());
                if (removed) {
                    SOutput.setText("Succsess: Staff Removed!   #Kicked!" + removeId);
                }
                else
                {
                    SOutput.setText("Error: No Staff Found with is id !" +removeId);
                }
            }
        );

        SSearchbtn.addActionListener(e->
            {
                String searchId = JOptionPane.showInputDialog(frame, "Enter Staff Id To Search :");
                if (searchId==null || searchId.trim().isEmpty()) {
                    SOutput.setText("Error: Enter a Valid Id!");
                    return;
                }

                MedicalStaff found = hospital.searchstaff(searchId.trim());
                if (found!=null) {
                    SOutput.setText(found.DisplayDetails());
                }
                else{
                    SOutput.setText("No Staff found with Id " + searchId);
                }
            }
        );

        SDisplaybtn.addActionListener(e->
            {
                if (hospital.getSList().isEmpty()) {
                    SOutput.setText("No Staff Found !");
                    return;
                }
                
                String result ="";
                for(MedicalStaff s : hospital.getSList())
                {
                    result += s.DisplayDetails()+ "\n\n";
                }
                SOutput.setText(result);
            }
        );




        Spanel.add(SInPanel , BorderLayout.NORTH);
        Spanel.add(SbtnPanel , BorderLayout.CENTER);
        Spanel.add(SScroll , BorderLayout.SOUTH);

        JPanel  Ppanel = new JPanel();
        Ppanel.setLayout(new BorderLayout());

        JPanel PInpanel = new JPanel();
        PInpanel.setLayout(new GridLayout(8 , 2 , 5 ,5 ));
        PInpanel.setBorder(BorderFactory.createTitledBorder("Patient Details"));

        JComboBox<String> Pbox = new JComboBox<>(new String[]{"InPatient" , "OutPatient"});
        Pbox.setFont(new Font("MV boli" , Font.BOLD , 11));
        
        JTextField PID = new JTextField();
        PID.setFont(new Font("MV boli" , Font.BOLD , 11));
        JTextField PName = new JTextField();
        PName.setFont(new Font("MV boli" , Font.BOLD , 11));
        JTextField PAge = new JTextField();
        PAge.setFont(new Font("MV boli" , Font.BOLD , 11));
        JTextField PContact= new JTextField();
        PContact.setFont(new Font("MV boli" , Font.BOLD , 11));
        JTextField PDoc = new JTextField();
        PDoc.setFont(new Font("MV boli" , Font.BOLD , 11));
        JLabel PExtra1L = new JLabel("Admission Date :");
        JTextField PExtra1 = new JTextField();
        PExtra1.setFont(new Font("MV boli" , Font.BOLD , 11));
        JLabel PExtra2L = new JLabel("Ward Number :");
        JTextField PExtra2 = new JTextField();
        PExtra2.setFont(new Font("MV boli" , Font.BOLD , 11));

        PInpanel.add(new JLabel("Patient Type :"));
        PInpanel.add(Pbox);
        PInpanel.add(new JLabel("ID :")); 
        PInpanel.add(PID);
        PInpanel.add(new JLabel("Name :")); 
        PInpanel.add(PName);
        PInpanel.add(new JLabel("Age :"));
        PInpanel.add(PAge);
        PInpanel.add(new JLabel("Contact :")); 
        PInpanel.add(PContact);
        PInpanel.add(new JLabel("Doctor Id :"));
         PInpanel.add(PDoc);
        PInpanel.add(PExtra1L);
        PInpanel.add(PExtra1);
        PInpanel.add(PExtra2L);
         PInpanel.add(PExtra2);

        Pbox.addActionListener(e->
            {
                String Selected = (String) Pbox.getSelectedItem();

                if (Selected.equals("InPatient")) {
                    PExtra1L.setText("Addmission Date :");
                    PExtra2L.setText("Ward Number :");
                }
                else 
                {
                    PExtra1L.setText("Appointement Date :");
                    PExtra2L.setText("Prescription :");
                }
            }
        );

        JPanel PbtnPanel = new JPanel();
        PbtnPanel.setLayout(new FlowLayout());

        JButton PAddbtn = new JButton("Add Patient");
        PAddbtn.setFont(new Font("MV boli" , Font.BOLD , 11));
        PAddbtn.setBackground(Color.LIGHT_GRAY);
        JButton PRemovebtn = new JButton("Remove Patient");
        PRemovebtn.setFont(new Font("MV boli" , Font.BOLD , 11));
        PRemovebtn.setBackground(Color.LIGHT_GRAY);
        JButton PSearchbtn = new JButton("Search Patient");
        PSearchbtn.setBackground(Color.LIGHT_GRAY);
        PSearchbtn.setFont(new Font("MV boli" , Font.BOLD , 11));
        JButton PDisplaybtn = new JButton("Display All");
        PDisplaybtn.setBackground(Color.LIGHT_GRAY);
        PDisplaybtn.setFont(new Font("MV boli" , Font.BOLD , 11));

        PbtnPanel.add(PAddbtn);
        PbtnPanel.add(PRemovebtn);
        PbtnPanel.add(PSearchbtn);
        PbtnPanel.add(PDisplaybtn);


        JTextArea POutput = new JTextArea(8 , 50);
        POutput.setEditable(false);
        POutput.setFont(new Font("MV boli" , Font.BOLD , 11));
        POutput.setBackground(Color.LIGHT_GRAY);
        JScrollPane PScroll = new JScrollPane(POutput);
        PScroll.setBorder(BorderFactory.createTitledBorder("Output"));


        PAddbtn.addActionListener(e->
            {
                String id = PID.getText().trim();
                String name = PName.getText().trim();
                String agestr = PAge.getText().trim();
                String contact = PContact.getText().trim();
                String docid = PDoc.getText().trim();
                String pextra1= PExtra1.getText().trim();
                String pextra2 =PExtra2.getText().trim();

                if (id.isEmpty() || name.isEmpty() || contact.isEmpty()|| agestr.isEmpty()|| docid.isEmpty()|| pextra1.isEmpty()|| pextra2.isEmpty()) {
                    POutput.setText("Error : All fields must be filled!");
                    return;
                }

                int age =  Integer.parseInt(agestr);
                String type = (String) Pbox.getSelectedItem();
                Patient patient = null;

                if (type.equals("InPatient")) {
                    patient = new InPatient(id, name, age, contact, docid, pextra1, pextra2);
                }
                else{
                    patient = new OutPatient(id, name, age, contact, docid, pextra1, pextra2);
                }

                try{
                    hospital.addpatient(patient);
                    POutput.setText("Succsess: " + name + "Added !");
                    PID.setText("");
                    PName.setText("");
                    PAge.setText("");
                    PContact.setText("");
                    PExtra1.setText("");
                    PExtra2.setText("");
                    
                }catch(IllegalArgumentException ex)
                {
                    POutput.setText("Errorr:" + ex.getMessage());
                }
            }
        );

        PRemovebtn.addActionListener(e->
            {
                String removeid = JOptionPane.showInputDialog(frame, "Enter patient Id to remove :" , "tittle" , JOptionPane.ERROR_MESSAGE);
                if (removeid == null || removeid.trim().isEmpty()) {
                    POutput.setText("Error : Enter a valid Id !" );
                    return;
                }
                boolean removed = hospital.removepatient(removeid.trim());
                if (removed) {
                    POutput.setText("Success: Patient Removed !");
                }
                else{
                    POutput.setText("NO patient Found with Id : " + removeid );
                }
            }
        );


        PSearchbtn.addActionListener(e->
            {
                String searchid = JOptionPane.showInputDialog(frame , "Enter Patient Id to Search :" );
                if (searchid==null || searchid.trim().isEmpty()) {
                    POutput.setText("Error : Enter a valid Id !");
                    return ;
                }

                Patient found  = hospital.searchPatient(searchid.trim());
                if (found!=null) {
                    POutput.setText(found.DisplayDetails());
                }
                else{
                    POutput.setText("NO Patient Found with Id "+ searchid);
                }
            }
        );

        PDisplaybtn.addActionListener(e->
            {
                if (hospital.getPList().isEmpty()) {
                    POutput.setText("NO Patient Found !");
                    return ;
                }

                String result ="" ;
                for (Patient p  : hospital.getPList()) {
                    result+=p.DisplayDetails() + "\n\n";
                }
                POutput.setText(result);

            }
        );

        Ppanel.add(PInpanel , BorderLayout.NORTH);
        Ppanel.add(PbtnPanel , BorderLayout.CENTER);
        Ppanel.add(PScroll , BorderLayout.SOUTH);


        


        JPanel Bpanel = new JPanel();
        Bpanel.setLayout(new BorderLayout());

        JPanel BInpanel = new JPanel();
        BInpanel.setLayout(new GridLayout(6 , 2 , 10 ,10));
        BInpanel.setBorder(BorderFactory.createTitledBorder("Bills Details"));

        JTextField BID = new JTextField();
        BID.setFont(new Font("MV boli" , Font.BOLD , 11));
        JTextField BpatID = new JTextField();
        BpatID.setFont(new Font("MV boli" , Font.BOLD , 11));
        JTextField BpatName = new JTextField();
        BpatName.setFont(new Font("MV boli" , Font.BOLD , 11));
        JTextField BCOn = new JTextField();
        BCOn.setFont(new Font("MV boli" , Font.BOLD , 11));
        JTextField BMedi = new JTextField();
        BMedi.setFont(new Font("MV boli" , Font.BOLD , 11));
        JTextField BRoomF = new JTextField();
        BRoomF.setFont(new Font("MV boli" , Font.BOLD , 11));

    
        BInpanel.add(new JLabel("Bill ID :")); BInpanel.add(BID);
        BInpanel.add(new JLabel("Patient ID :")); BInpanel.add(BpatID);
        BInpanel.add(new JLabel("Patient Name :")); BInpanel.add(BpatName);
        BInpanel.add(new JLabel("Consulataion Fee :")); BInpanel.add(BCOn);
        BInpanel.add(new JLabel("Medicine Fee :")); BInpanel.add(BMedi);
        BInpanel.add(new JLabel("Room Fee :")); BInpanel.add(BRoomF);

         JPanel BbtnPanel = new JPanel();
        BbtnPanel.setLayout(new FlowLayout());

        JButton BGenbtn = new JButton("Generate Bills");
        BGenbtn.setFont(new Font("MV boli" , Font.BOLD , 11));
        BGenbtn.setBackground(Color.LIGHT_GRAY);
        JButton BDisbtn = new JButton("Display Bills");
        BDisbtn.setBackground(Color.LIGHT_GRAY);
        BDisbtn.setFont(new Font("MV boli" , Font.BOLD , 11));

        BbtnPanel.add(BGenbtn);
        BbtnPanel.add(BDisbtn);


        JTextArea BOutput = new JTextArea(8 , 50);
        BOutput.setEditable(false);
        BOutput.setFont(new Font("MV boli" , Font.BOLD , 11));
        BOutput.setBackground(Color.LIGHT_GRAY);
        JScrollPane BScroll = new JScrollPane(BOutput);
        BScroll.setBorder(BorderFactory.createTitledBorder("Output"));
        
        BGenbtn.addActionListener(e->
            {
                String bId = BID.getText().trim();
                String bpname = BpatID.getText().trim();
                String bpid = BpatID.getText().trim();
                String consstr = BCOn.getText().trim();
                String medstr= BMedi.getText().trim();
                String roomf = BRoomF.getText().trim();

                if (bId.isEmpty() || bpname.isEmpty() || bpid.isEmpty() || consstr.isEmpty() || medstr.isEmpty() || roomf.isEmpty()) {
                    BOutput.setText("Error : All input field must be filled !");
                    return;
                }

                double confee =Double.parseDouble(consstr);
                double medfee = Double.parseDouble(medstr);
                double roomfee = Double.parseDouble(roomf);

                Bill bill = new Bill(bId, bpid, bpname, confee, medfee, roomfee);

                hospital.addbill(bill);
                BOutput.setText(bill.DiaplayBill());



                BID.setText("");
                BpatID.setText("");
                BpatName.setText("");
                BCOn.setText("");
                BMedi.setText("");
                BRoomF.setText("");

            }
        );

        BDisbtn.addActionListener(e->
            {
                if (hospital.getBList().isEmpty()) {
                    BOutput.setText("No Bill Found !");
                    return;
                }

                String result = "";
                for(Bill b : hospital.getBList())
                {
                    result+=b.DiaplayBill() + "\n\n";
                }

                BOutput.setText(result);
            }
        );


        Bpanel.add(BInpanel , BorderLayout.NORTH);
        Bpanel.add(BbtnPanel , BorderLayout.CENTER);
        Bpanel.add(BScroll , BorderLayout.SOUTH);




        
        tabess.setComponentAt(0, Spanel);
        tabess.setComponentAt(1, Ppanel);
        tabess.setComponentAt(2, Bpanel);



        frame.add(tabess);
        frame.setVisible(true);
        frame.pack();

    }
}
