
package com.domusuniversia.residencia.dto;

import com.domusuniversia.residencia.model.RoomType;
import com.domusuniversia.residencia.model.StayDuration;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class PreSaveRequest {

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100)
    private String name;

    @NotBlank(message = "Los apellidos son obligatorios")
    @Size(max = 150)
    private String surname;

    @NotNull(message = "La fecha de nacimiento es obligatoria")
    @Past(message = "La fecha de nacimiento debe ser anterior a hoy")
    private LocalDate birthDate;

    @NotBlank(message = "Los estudios son obligatorios")
    @Size(max = 150)
    private String education;

    @NotNull(message = "El tipo de estancia es obligatorio")
    private StayDuration stayDuration;

    @NotNull(message = "El tipo de habitación es obligatorio")
    private RoomType roomType;

    @NotBlank(message = "El email es obligatorio")
    @Email(message = "El email no tiene un formato válido")
    @Size(max = 254)
    private String email;

    @NotBlank(message = "El teléfono es obligatorio")
    @Size(max = 25)
    @Pattern(
            regexp = "^[+]?[-0-9\\s().]{7,25}$",
            message = "El teléfono no tiene un formato válido"
    )
    private String phoneNumber;

    @AssertTrue(message = "Debes aceptar el consentimiento")
    private boolean consent;
}
