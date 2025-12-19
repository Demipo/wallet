package com.naijasettlement.wallet.entity;

import com.naijasettlement.wallet.enums.TransactionType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "transaction")
public class Transaction {
    @Id
    @GeneratedValue
    private Long id;

    @Column(nullable = false)
    private String fromWalletId;

    @Column(nullable = false)
    private String toWalletId;

    @Column(nullable = false)
    private Long amount;

    @Column(nullable = false, unique = true)
    private String reference;
}
