package com.domusuniversia.residencia.service;

import com.domusuniversia.residencia.model.GoogleSheetsOutbox;
import com.domusuniversia.residencia.model.PreSave;
import com.domusuniversia.residencia.model.SyncStatus;
import com.domusuniversia.residencia.repository.GoogleSheetsOutboxRepository;
import com.domusuniversia.residencia.repository.PreSaveRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PreSaveSyncService {

    private final GoogleSheetsOutboxRepository outboxRepository;
    private final PreSaveRepository preSaveRepository;
    private final GoogleSheetsService googleSheetsService;

    @Scheduled(fixedDelayString = "${google.sheets.sync-interval-ms:30000}")
    public void syncPending() {

        List<GoogleSheetsOutbox> pending =
                outboxRepository.findTop20ByStatusOrderByCreatedAtAsc(
                        SyncStatus.PENDING
                );

        for (GoogleSheetsOutbox outbox : pending) {
            try {
                PreSave preSave = preSaveRepository.findById(
                        outbox.getPreSaveId()
                ).orElseThrow(() ->
                        new IllegalStateException(
                                "No existe la preinscripción " + outbox.getPreSaveId()
                        )
                );

                googleSheetsService.addPreSave(preSave);

                outbox.setStatus(SyncStatus.SYNCED);
                outbox.setSyncedAt(LocalDateTime.now());
                outbox.setLastError(null);

                outboxRepository.save(outbox);

            } catch (Exception e) {

                outbox.setAttempts(outbox.getAttempts() + 1);

                String error = e.getMessage();
                if (error == null) {
                    error = e.getClass().getSimpleName();
                }

                outbox.setLastError(
                        error.length() > 2000
                                ? error.substring(0, 2000)
                                : error
                );

                outboxRepository.save(outbox);

                System.err.println(
                        "Error sincronizando preinscripción "
                                + outbox.getPreSaveId() + ": " + error
                );
            }
        }
    }
}