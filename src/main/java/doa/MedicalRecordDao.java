package doa;

import pojo.MedicalRecord;
import java.util.List;

public interface MedicalRecordDao {
    void addRecord(MedicalRecord record);
    MedicalRecord getRecordById(int recordId);
    List<MedicalRecord> getAllRecords();
    void updateRecord(MedicalRecord record);
    void deleteRecord(int recordId);
}

