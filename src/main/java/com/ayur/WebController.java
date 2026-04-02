package com.ayur;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class WebController {

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private PrescriptionRepository prescriptionRepository;

    // ---------------- HOME ----------------
    @GetMapping("/")
    public String home() {
        return "redirect:/login";
    }

    // ---------------- AUTH ----------------
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/signup")
    public String signup() {
        return "signup";
    }

    // ---------------- PATIENT DASHBOARD ----------------
    @GetMapping("/patient-dashboard")
    public String patient(Model model) {

        Client patient = clientRepository.findAll()
                .stream()
                .filter(c -> "PATIENT".equalsIgnoreCase(c.getRole()))
                .findFirst()
                .orElse(new Client());

        model.addAttribute("patient", patient);

        return "patient";
    }

    // ---------------- DOCTOR DASHBOARD ----------------
    @GetMapping("/doctor-dashboard")
    public String doctor() {
        return "doctor";
    }

    // ---------------- ADMIN DASHBOARD ----------------
    @GetMapping("/admin-dashboard")
    public String admin(Model model) {

        long patientCount = clientRepository.count();
        long appointmentCount = appointmentRepository.count();

        model.addAttribute("patientCount", patientCount);
        model.addAttribute("appointmentCount", appointmentCount);

        return "admin";
    }

    // ---------------- ADMIN PAGES ----------------
    @GetMapping("/manage-doctors")
    public String manageDoctors() {
        return "manage-doctors";
    }

    @GetMapping("/medicine-stock")
    public String medicineStock() {
        return "medicine-stock";
    }

    @GetMapping("/room-allocation")
    public String roomAllocation() {
        return "room-allocation";
    }

    // ---------------- APPOINTMENTS ----------------
    @GetMapping("/appointments")
    public String appointments(Model model) {

        List<Appointment> appointments = appointmentRepository.findAll();
        model.addAttribute("appointments", appointments);

        return "appointments";
    }

    // ---------------- MY DOCTOR ----------------
    @GetMapping("/my-doctor")
    public String myDoctor() {
        return "doctor-view";
    }

    // ---------------- PRESCRIPTION HISTORY ----------------
    @GetMapping("/history/{patientId}")
    public String viewHistory(@PathVariable Long patientId, Model model) {

        List<Prescription> prescriptions =
                prescriptionRepository.findByPatientId(patientId);

        model.addAttribute("prescriptions", prescriptions);

        return "history";
    }
}