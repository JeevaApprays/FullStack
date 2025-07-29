package com.examly.springapp.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Pet {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank @Size(min = 2, max = 50)
    private String name;

    @NotBlank
    private String species;

    @NotBlank
    private String breed;

    @NotNull @Min(0)
    private Integer age;

    @Size(max = 500)
    private String description;

    private String imageUrl;

    @NotNull @Pattern(regexp="Available|Pending|Adopted")
    private String adoptionStatus;

    // getters + setters...
    // (e.g. public Long getId() / public void setId(Long id), etc.)
}
