package com.example.bank.entity;

import jakarta.persistence.Entity;
import lombok.*;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class SavingsAccount extends Account {
    private double interestRate;
}
