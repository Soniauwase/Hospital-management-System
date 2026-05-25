public class Pharmacist extends  Persons{
    public Pharmacist(String name, int id, String role) {
        super(name, id, role);
    }

    @Override
    public double billingoperation(double amount) {
        return amount;
    }
}
