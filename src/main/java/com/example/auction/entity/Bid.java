package com.example.auction.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "bids")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Bid {

    @Id
    @GeneratedValue(generator = "UUID")
    @Column(name = "bid_id", updatable = false, nullable = false)
    private UUID bidId;

    @ManyToOne
    @JoinColumn(name = "item_id")
    private Item item;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @Column(nullable = false)
    private Double bidAmount;

    private OffsetDateTime bidTime;

    private Boolean isWinner = false;

    @PrePersist
    public void prePersist() {
        bidTime = OffsetDateTime.now();
    }
}
