
package com.domusuniversia.residencia;

import com.google.api.services.sheets.v4.Sheets;
import com.google.api.services.sheets.v4.model.ValueRange;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class GoogleSheetsConnectionTest {

    @Autowired
    private Sheets sheets;

    @Value("${google.sheets.spreadsheet-id}")
    private String spreadsheetId;

    @Test
    void shouldConnectToGoogleSheets() throws IOException {

        ValueRange response = sheets.spreadsheets()
                .values()
                .get(spreadsheetId, "A1:I1")
                .execute();

        assertNotNull(response.getValues());

        System.out.println("¡Conexión correcta con Google Sheets!");
        System.out.println("Encabezados: " + response.getValues());
    }
}
