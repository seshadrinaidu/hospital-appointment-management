package com.msn.hospital_appointment_management.Service;

import com.msn.hospital_appointment_management.entity.HospitalEntity;
import com.msn.hospital_appointment_management.repository.HospitalRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HospitalServiceImpl implements HospitalService{
    @Autowired
    HospitalRepo hospitalRepo;
    @Override
    public HospitalEntity appointPatient(HospitalEntity hospitalEntity) {
        return hospitalRepo.save(hospitalEntity);
    }

    @Override
    public List<HospitalEntity> getAllPatients() {
        return hospitalRepo.findAll();
    }

    @Override
    public HospitalEntity getPatientById(Long id) {
        return hospitalRepo.findById(id).get();
    }

    @Override
    public HospitalEntity updatePatientDetailsById(HospitalEntity hospitalEntity, Long id) {
        HospitalEntity hospitalEntity1=getPatientById(id);
        hospitalEntity1.setPatientName(hospitalEntity.getPatientName());
        hospitalEntity1.setDoctorName(hospitalEntity.getDoctorName());
        hospitalEntity1.setPatientAge(hospitalEntity.getPatientAge());
        hospitalEntity1.setAppointmentDate(hospitalEntity.getAppointmentDate());
        hospitalEntity1.setAppointmentTime(hospitalEntity.getAppointmentTime());
        hospitalEntity1.setReason(hospitalEntity.getReason());
        hospitalEntity1.setAppointmentStatus(hospitalEntity.getAppointmentStatus());
        return hospitalRepo.save(hospitalEntity1);
    }

    @Override
    public void deletePatientDetailsById(Long id) {
        hospitalRepo.deleteById(id);

    }
}
