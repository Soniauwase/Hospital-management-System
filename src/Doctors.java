public class Doctors extends  Persons {
    private int appointmentNumber;

    public Doctors(String name, int id, String role) {
        super(name, id, role);


    }
    public  Doctors(String name,int id, String role,int appointmentNumber){
        super(name,id,role);
        this.appointmentNumber=appointmentNumber;

    }
    //public Doctors(){
        //super();

   // }

    @Override
    public void medicalHistoryTracking() {
        System.out.println(" your medical background is good");
    }

    @Override
    public void appointmentScheduling() {
        System.out.println("  Appointment:you will  come back after 2 months!");
    }

}
