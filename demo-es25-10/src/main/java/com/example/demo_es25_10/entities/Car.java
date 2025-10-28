package com.example.demo_es25_10.entities;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "CAR")
@Data
public class Car implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@SequenceGenerator(name = "CarSequence", sequenceName = "CAR_ID_CAR_SEQ", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "CarSequence")
	@Column(name = "ID_CAR", unique = true, nullable = false)
	private Long id;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "TYPE", nullable = false, length = 50)
	private CarType type;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "COLOR", nullable = false, length = 50)
	private CarColor color;

	@Column(name = "DESCRIPTION", nullable = true)
	private String description;

	@Column(name = "MODELNAME", nullable = false)
	private String modelName;
}
