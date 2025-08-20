package pojo;



public class Appointment {
    private int appointmentId;
    private int patientId;
    private int doctorId;
    private String notes;

    public Appointment() {}

    public Appointment(int appointmentId, int patientId, int doctorId, String notes) {
        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.notes = notes;
    }

    public int getAppointmentId() { return appointmentId; }
    public void setAppointmentId(int appointmentId) { this.appointmentId = appointmentId; }

    public int getPatientId() { return patientId; }
    public void setPatientId(int patientId) { this.patientId = patientId; }

    public int getDoctorId() { return doctorId; }
    public void setDoctorId(int doctorId) { this.doctorId = doctorId; }
    
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    

    @Override
    public String toString() {
        return" [Appointment_id=" + appointmentId + ", patientId=" + patientId + ", doctorId=" + doctorId+" , notes=" + notes+ "]";
              
    }
}

