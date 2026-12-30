package com.msn.hospital_appointment_management.repository;

import com.msn.hospital_appointment_management.entity.HospitalEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HospitalRepo extends JpaRepository<HospitalEntity,Long> {
}
