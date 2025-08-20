package doa;

import pojo.Appointment;
import java.util.List;

public interface AppointmentDao {
    void addAppointment(Appointment appointment);
    Appointment getAppointmentById(int appointmentId);
    List<Appointment> getAllAppointments();
    void updateAppointment(Appointment appointment);
    void deleteAppointment(int appointmentId);
}

