package com.college.bustracker.entity;

import com.college.bustracker.enums.BusType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "buses")
public class Bus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "bus_name", nullable = false, unique = true, length = 50)
    private String busName;

    @Column(name = "bus_number", length = 20)
    private String busNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private BusType type;

    @Column(name = "capacity")
    private Integer capacity;

    @Column(name = "is_active")
    private Boolean isActive;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        if (this.isActive == null) {
            this.isActive = true;
        }
        if (this.type == null) {
            this.type = BusType.BUS;
        }
        this.createdAt = LocalDateTime.now();
    }
}