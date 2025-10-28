package com.example.demo_es25_10.entities;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="USER")
@Data
public class User {
    @Id
    @SequenceGenerator(name = "UserSequence", sequenceName = "USER_ID_USER_SEQ", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "UserSequence")
	@Column(name = "ID_USER", unique = true, nullable = false)
    private Long id;
    private String nome;
    private String cognome;

}

