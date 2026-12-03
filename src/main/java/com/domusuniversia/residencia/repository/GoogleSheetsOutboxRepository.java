package com.domusuniversia.residencia.repository;

import com.domusuniversia.residencia.model.GoogleSheetsOutbox;
import com.domusuniversia.residencia.model.SyncStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GoogleSheetsOutboxRepository
        extends JpaRepository<GoogleSheetsOutbox, Long> {

    List<GoogleSheetsOutbox> findTop20ByStatusOrderByCreatedAtAsc(
            SyncStatus status
    );
}