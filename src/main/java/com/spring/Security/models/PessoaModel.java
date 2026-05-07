package com.spring.Security.models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "tbl_pessoas")
@Data
public class PessoaModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
}