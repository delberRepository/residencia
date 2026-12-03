package com.domusuniversia.residencia.service;

import com.domusuniversia.residencia.model.PreSave;
import com.google.api.services.sheets.v4.Sheets;
import com.google.api.services.sheets.v4.model.ValueRange;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

@Service
public class GoogleSheetsService {

    private final Sheets sheets;

    @Value("${google.sheets.spreadsheet-id}")
    private String spreadsheetId;

    public GoogleSheetsService(Sheets sheets) {
        this.sheets = sheets;
    }

    public void addPreSave(PreSave preSave) throws IOException {

        Long preSaveId = preSave.getId();

        // Comprobar si esta preinscripción ya está en Google Sheets.
        if (alreadyExists(preSaveId)) {
            return;
        }

        List<Object> row = Arrays.asList(
                value(preSave.getName()),
                value(preSave.getSurname()),
                preSave.getBirthDate() != null
                        ? preSave.getBirthDate().toString() : "",
                value(preSave.getEducation()),
                preSave.getStayDuration() != null
                        ? preSave.getStayDuration().name() : "",
                preSave.getRoomType() != null
                        ? preSave.getRoomType().name() : "",
                value(preSave.getEmail()),
                value(preSave.getPhoneNumber()),
                preSave.isConsent(),
                preSaveId.toString()
        );

        ValueRange body = new ValueRange()
                .setValues(List.of(row));

        sheets.spreadsheets()
                .values()
                .append(spreadsheetId, "A:J", body)
                .setValueInputOption("RAW")
                .setInsertDataOption("INSERT_ROWS")
                .execute();
    }

    private boolean alreadyExists(Long preSaveId) throws IOException {

        ValueRange response = sheets.spreadsheets()
                .values()
                .get(spreadsheetId, "J2:J")
                .execute();

        if (response.getValues() == null) {
            return false;
        }

        for (List<Object> row : response.getValues()) {
            if (!row.isEmpty()
                    && preSaveId.toString().equals(String.valueOf(row.get(0)))) {
                return true;
            }
        }

        return false;
    }

    private String value(String text) {
        return text != null ? text : "";
    }
}