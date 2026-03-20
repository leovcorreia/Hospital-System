package com.hospital.hospital.entities;


import com.hospital.hospital.dto.hospital.HospitalDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "hospitals")
public class Hospital {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String phone;

    @Column(unique = true)
    private String cnpj;

    private Integer ward_quantity;

    // alas
    @OneToMany(mappedBy = "hospital")
    private Set<Ward> wards = new HashSet<>();

}
