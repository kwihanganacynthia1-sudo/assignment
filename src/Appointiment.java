public class Appointiment extends Person {
private  String appointiment;
private String pantientname;
private String doctarname;
private  int date;
private  String reason;

    public Appointiment(String name, int age, int id, String appointiment, String pantientname, String doctarname, int date, String reason) {
        super(name, age, id);
        this.appointiment = appointiment;
        this.pantientname = pantientname;
        this.doctarname = doctarname;
        this.date = date;
        this.reason = reason;
    }

    public String getAppointiment() {
        return appointiment;
    }

    public void setAppointiment(String appointiment) {
        this.appointiment = appointiment;
    }

    public String getPantientname() {
        return pantientname;
    }

    public void setPantientname(String pantientname) {
        this.pantientname = pantientname;
    }

    public String getDoctarname() {
        return doctarname;
    }

    public void setDoctarname(String doctarname) {
        this.doctarname = doctarname;
    }

    public int getDate() {
        return date;
    }

    public void setDate(int date) {
        this.date = date;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    @Override
    public String toString() {
        return "Appointiment{" +
                "appointiment='" + appointiment + '\'' +
                ", pantientname='" + pantientname + '\'' +
                ", doctarname='" + doctarname + '\'' +
                ", date=" + date +
                ", reason='" + reason + '\'' +
                '}';
    }
}
