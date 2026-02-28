package com.example.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Patients {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long regId;
  @Column(name = "patients_name")
	private String name;

  @Column(name = "patient_phone_number")
	private String phone;
  @Column(name = "password")
	private String password;
}
