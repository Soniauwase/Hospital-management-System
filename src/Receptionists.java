public class Receptionists  extends  Persons{
    public Receptionists(String name, int id, String role) {
        super(name, id, role);
    }

    @Override
    public void patientRegistration() {
        System.out.println(" I need to register you in our system, your detail please? ");
    }

    @Override
    public void emergencyCaseHandling() {
        System.out.println(" WELCOME please ! what is your case? ");
    }
}
