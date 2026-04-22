package com.example.java_web_ss13_b3.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "prescription")
public class Prescription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String patientName;

    @OneToMany(
            mappedBy = "prescription",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY,
            orphanRemoval = true
    )
    private List<PrescriptionDetail> details;
    public Long getId() {
        return id;
    }

    public String getPatientName() {
        return patientName;
    }

    public List<PrescriptionDetail> getDetails() {
        return details;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public void setDetails(List<PrescriptionDetail> details) {
        this.details = details;
    }
}