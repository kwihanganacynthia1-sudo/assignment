public class Pantient extends Person {
    private String disease;
    private String medicalHistory;
    private int phoneNumber;
    private String gender;
    private String email;

    public Pantient(String name, int age, int id, String disease, String medicalHistory, int phoneNumber, String gender, String email) {
        super(name, age, id);
        this.disease = disease;
        this.medicalHistory = medicalHistory;
        this.phoneNumber = phoneNumber;
        this.gender = gender;
        this.email = email;
    }

    public String getDisease() {
        return disease;
    }

    public String getMedicalHistory() {
        return medicalHistory;
    }

    public int getPhoneNumber() {
        return phoneNumber;
    }

    public String getGender() {
        return gender;
    }

    public String getEmail() {
        return email;
    }

    public void setDisease(String disease) {
        this.disease = disease;
    }

    public void setMedicalHistory(String medicalHistory) {
        this.medicalHistory = medicalHistory;
    }

    public void setPhoneNumber(int phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Pantient{" +
                "disease='" + disease + '\'' +
                ", medicalHistory='" + medicalHistory + '\'' +
                ", phoneNumber=" + phoneNumber +
                ", gender='" + gender + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}









