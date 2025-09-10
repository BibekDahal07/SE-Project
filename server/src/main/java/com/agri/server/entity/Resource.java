package com.agri.server.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "resources")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Resource {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable=false, length = 120)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false, length = 30)
    private Type type;

    @Column(nullable = false, length = 30)
    private String unit;

    @Column(name="total_quantity", nullable = false)
    private Double total_Quantity;

    @Column(name = "available_quantity", nullable = false)
    private Double available_Quantity;

    @Column(length = 120)
    private String location;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate(){
        this.createdAt = LocalDateTime.now();
    }

    public enum Type{
        WATER,
        FERTILIZER,
        SEEDS,
        EQUIPMENT,
        OTHER
    }
}