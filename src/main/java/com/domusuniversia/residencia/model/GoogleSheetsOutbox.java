package com.domusuniversia.residencia.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "google_sheets_outbox",
        uniqueConstraints = @UniqueConstraint(
                columnNames = "pre_save_id"
        )
)
@Getter
@Setter
@NoArgsConstructor
public class GoogleSheetsOutbox {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "pre_save_id", nullable = false)
    private Long preSaveId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SyncStatus status = SyncStatus.PENDING;

    private int attempts = 0;

    @Column(length = 2000)
    private String lastError;

    private LocalDateTime createdAt;

    private LocalDateTime syncedAt;

    @PrePersist
    public void onCreate() {
        createdAt = LocalDateTime.now();
    }
}