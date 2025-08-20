package doa;

import pojo.Doctor;
import java.util.List;

public interface DoctorDao {
    void addDoctor(Doctor doctor);
    Doctor getDoctorById(int doctorId);
    List<Doctor> getAllDoctors();
    void updateDoctor(Doctor doctor);
    void deleteDoctor(int doctorId);
}

