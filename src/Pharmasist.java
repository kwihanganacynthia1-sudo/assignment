public class Pharmasist extends Person {
 private String department;
 private String medecine;
 private double amount;

    public Pharmasist(String name, int age, int id, String department, String medecine, double amount) {
        super(name, age, id);
        this.department = department;
        this.medecine = medecine;
        this.amount=amount;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getMedecine() {
        return medecine;
    }

    public double getAmount() {
        return amount;
    }

    public void setMedecine(String medecine) {
        this.medecine = medecine;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }


    @Override
    public String toString() {
        return "Pharmasist{" +
                "department='" + department + '\'' +
                ", medecine='" + medecine + '\'' +
                ", amount=" + amount +
                '}';
    }
}

