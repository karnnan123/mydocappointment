package com.bookmyservice.service;

import com.bookmyservice.dto.AppointmentRequest;
import com.bookmyservice.entity.Appointment;
import com.bookmyservice.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.Random;

@Service
public class AppointmentService {
    
    @Autowired
    private AppointmentRepository appointmentRepository;
    
    public Appointment createAppointmentFromRequest(AppointmentRequest request) {
        Appointment appointment = new Appointment();
        appointment.setCustomerId(1L);
        appointment.setServiceId(1L);
        appointment.setPatientName(request.getPatientName());
        appointment.setPatientPlace(request.getPatientPlace());
        appointment.setPatientAddress(request.getPatientAddress());
        appointment.setPatientGender(request.getPatientGender());
        appointment.setPatientEmail(request.getPatientEmail());
        appointment.setDoctorName(request.getDoctorName());
        appointment.setAppointmentDateTime(request.getAppointmentDateTime());
        appointment.setTokenNumber(new Random().nextInt(100) + 1);
        appointment.setPaymentId("PAY_" + UUID.randomUUID().toString().substring(0, 8));
        appointment.setPaymentStatus(Appointment.PaymentStatus.PAID);
        appointment.setStatus(Appointment.Status.PENDING);
        return appointmentRepository.save(appointment);
    }
    
    public Appointment createAppointment(Appointment appointment) {
        appointment.setPaymentId("PAY_" + UUID.randomUUID().toString().substring(0, 8));
        appointment.setPaymentStatus(Appointment.PaymentStatus.PAID);
        appointment.setStatus(Appointment.Status.CONFIRMED);
        return appointmentRepository.save(appointment);
    }
    
    public List<Appointment> getCustomerAppointments(Long customerId) {
        return appointmentRepository.findByCustomerId(customerId);
    }
    
    public Appointment updateAppointmentStatus(Long appointmentId, Appointment.Status status) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
            .orElseThrow(() -> new RuntimeException("Appointment not found"));
        appointment.setStatus(status);
        return appointmentRepository.save(appointment);
    }
}