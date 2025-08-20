package service;

import doa.PatientDao;
import doa.impl.PatientDAOImpl;
import pojo.Patient;

import java.util.List;

public class HospitalService {
    private final PatientDao patientDao = new PatientDAOImpl();

    public void addPatient(Patient patient) {
        patientDao.addPatient(patient);
    }

    public Patient getPatient(int id) {
        return patientDao.getPatientById(id);
    }

    public List<Patient> getAllPatients() {
        return patientDao.getAllPatients();
    }

    public void updatePatient(Patient patient) {
        patientDao.updatePatient(patient);
    }

    public void deletePatient(int id) {
        patientDao.deletePatient(id);
    }
}

