package com.example.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Doctors 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long regId;
	private String doctorName;
	private String doctorId;
	private String password;
	
}
