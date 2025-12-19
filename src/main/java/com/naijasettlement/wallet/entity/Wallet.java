package com.naijasettlement.wallet.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


@Entity
@Getter
@Setter
@Table(name = "wallets")
public class Wallet {
    @Id
    @GeneratedValue
    private Long id;

    @Column(nullable = false)
    private String walletId;

    @Column(nullable = false)
    private Long balance;
}
