package com.msn.hospital_appointment_management.Controller;

import com.msn.hospital_appointment_management.Service.HospitalService;
import com.msn.hospital_appointment_management.entity.HospitalEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
// Base URL: http://localhost:8431/hospitalAppointments
@RequestMapping("/hospitalAppointments")
public class HospitalController {

    @Autowired
    private HospitalService hospitalService;

    // POST : http://localhost:8431/hospitalAppointments
    @PostMapping
    public HospitalEntity appointPatients(@RequestBody HospitalEntity hospitalEntity) {
        return hospitalService.appointPatient(hospitalEntity);
    }

    // GET : http://localhost:8431/hospitalAppointments
    @GetMapping
    public List<HospitalEntity> getAllPatientDetails() {
        return hospitalService.getAllPatients();
    }

    // GET : http://localhost:8431/hospitalAppointments/getPatientDetailsById/{id}
    @GetMapping("/getPatientDetailsById/{id}")
    public HospitalEntity getPatientDetailsById(@PathVariable("id") Long id) {
        return hospitalService.getPatientById(id);
    }

    // PUT : http://localhost:8431/hospitalAppointments/updatePatientDetailsById/{id}
    @PutMapping("/updatePatientDetailsById/{id}")
    public HospitalEntity updatePatientDetailsById(@PathVariable("id") Long id, @RequestBody HospitalEntity hospitalEntity) {
        return hospitalService.updatePatientDetailsById(hospitalEntity, id);
    }

    // DELETE : http://localhost:8431/hospitalAppointments/deletePatientById/{id}
    @DeleteMapping("/deletePatientById/{id}")
    public String deletePatientById(@PathVariable("id") Long id) {
        hospitalService.deletePatientDetailsById(id);
        return "Patient Details with ID " + id + " Deleted successfully";
    }
}
