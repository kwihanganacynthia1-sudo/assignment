public class Pantient extends Doctar {
    private String disease;
    private String medicalHistory;
    private String phoneNumber;
    private String gender;

    public Pantient(String name, int id, int age, String role, String disease, String medicalHistory, String phoneNumber, String gender) {
        super(name, id, age, role);
        this.disease = disease;
        this.medicalHistory = medicalHistory;
        this.phoneNumber = phoneNumber;
        this.gender = gender;
    }

    public Pantient(String name, int id, int age, String role) {
        super(name, id, age, role);



    }

    public String getDisease() {
        return disease;
    }

    public void setDisease(String disease) {
        this.disease = disease;
    }

    public String getMedicalHistory() {
        return medicalHistory;
    }

    public void setMedicalHistory(String medicalHistory) {
        this.medicalHistory = medicalHistory;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }
}
