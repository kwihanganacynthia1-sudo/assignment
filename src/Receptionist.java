public class Receptionist extends Person{
    private String depatment;
    private String shift;
    private int desknumber;
    private double amount;

    public Receptionist(String name, int age, int id, String depatment, String shift, int desknumber, double amount) {
        super(name, age, id);
        this.depatment = depatment;
        this.shift = shift;
        this.desknumber = desknumber;
        this.amount=amount;
    }


    public String getDepatment() {
        return depatment;
    }

    public String getShift() {
        return shift;
    }

    public double getAmount() {
        return amount;
    }

    public int getDesknumber() {
        return desknumber;

    }

    public void setDepatment(String depatment) {
        this.depatment = depatment;
    }

    public void setShift(String shift) {
        this.shift = shift;
    }

    public void setDesknumber(int desknumber) {
        this.desknumber = desknumber;

    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    @Override
    public String toString() {
        return "Receptionist{" +
                "depatment='" + depatment + '\'' +
                ", shift='" + shift + '\'' +
                ", desknumber=" + desknumber +
                ", amount=" + amount +
                '}';
    }

}


