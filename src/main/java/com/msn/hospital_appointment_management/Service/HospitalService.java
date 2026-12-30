package com.msn.hospital_appointment_management.Service;

import com.msn.hospital_appointment_management.entity.HospitalEntity;

import java.util.List;

public interface HospitalService {
    HospitalEntity appointPatient(HospitalEntity hospitalEntity);
    List<HospitalEntity> getAllPatients();
    HospitalEntity getPatientById(Long id);
    HospitalEntity updatePatientDetailsById(HospitalEntity hospitalEntity,Long id);
    void deletePatientDetailsById(Long id);
}
