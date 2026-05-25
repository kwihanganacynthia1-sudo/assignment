public class Receptionist extends Doctar{
    private String shift;
    private double salary;

    public Receptionist(String name, int id, int age, String role,String shift, double salary) {
        super(name, id, age, role);
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void setShift(String shift) {
        this.shift = shift;
    }
}
