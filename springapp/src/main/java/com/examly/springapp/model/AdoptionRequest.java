package com.examly.springapp.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

@Entity
public class AdoptionRequest {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private Long petId;

    @NotBlank @Size(min=2, max=100)
    private String applicantName;

    @NotBlank @Email
    private String applicantEmail;

    @NotBlank
    private String applicantPhone;

    @NotNull @Pattern(regexp="Pending|Approved|Rejected")
    private String status;

    private LocalDateTime submissionDate;

    // getters + setters...
}
