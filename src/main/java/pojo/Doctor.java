package pojo;

public class Doctor {
    private int doctorId;
    private String name;
    private String specialization;
    private int phone;

    public Doctor() {}

    public Doctor(int doctorId, String name, String specialization, int phone) {
        this.doctorId = doctorId;
        this.name = name;
        this.specialization = specialization;
        this.phone = phone;
    }

    public int getDoctorId() { return doctorId; }
    public void setDoctorId(int doctorId) { this.doctorId = doctorId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }
    
    public int getPhone() { return phone; }
    public void setPhone(int phone) { this.phone = phone; }

    @Override
    public String toString() {
        return "[Doctor_id=" + doctorId + ", name=" + name + ", specialization=" + specialization + ", phone=" + phone +"]";
    }
}

