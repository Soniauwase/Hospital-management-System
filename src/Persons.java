public class Persons {
    private String  Name;
    private  int Id;
    private  String  role;

    public Persons(String name, int id, String role) {
         Name = name;
        Id = id;
        this.role= role;

    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
    public  void patientRegistration(){
        System.out.println(" what assurance you use?");
    }
    public void appointmentScheduling(){
        System.out.println(" you have to come back after 2 months");

    }
    public  double billingoperation( double amount){
        return  amount;
    }
    public void medicalHistoryTracking(){
        System.out.println(" your  medical background");
    }
    public void emergencyCaseHandling(){
        System.out.println("Emergencies");
    }


    public void  display() {
        System.out.println(" personalName:"+ getName());
        System.out.println(" personal ID:"+ getId());
        System.out.println(" personal role:"+getRole());

    }

    @Override
    public String toString() {
        return "Persons{" +
                "Name='" + Name + '\'' +
                ", Id=" + Id +
                ", role='" + role + '\'' +
                '}';
    }
}





