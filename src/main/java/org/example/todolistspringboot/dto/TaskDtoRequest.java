package org.example.todolistspringboot.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.todolistspringboot.entity.TaskStatus;


import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TaskDtoRequest {
    @NotBlank
    @Schema(description = "РќР°Р·РІР°РЅРёРµ Р·Р°РґР°С‡Рё", example = "РљСѓРїРёС‚СЊ РїСЂРѕРґСѓРєС‚С‹", required = true)
    private String title;

    @NotBlank
    @Schema(description = "РћРїРёСЃР°РЅРёРµ Р·Р°РґР°С‡Рё", example = "РљСѓРїРёС‚СЊ РјРѕР»РѕРєРѕ Рё С…Р»РµР±", required = true)
    private String description;

    @NotNull
    @Schema(description = "РЎС‚Р°С‚СѓСЃ Р·Р°РґР°С‡Рё", example = "NEW", required = true)
    private TaskStatus status;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @Schema(description = "Р”Р°С‚Р° СЃРѕР·РґР°РЅРёСЏ Р·Р°РґР°С‡Рё", example = "2025-08-16T12:34:56", accessMode = Schema.AccessMode.READ_ONLY)
    private LocalDateTime createdAt;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @Schema(description = "Р”Р°С‚Р° РѕР±РЅРѕРІР»РµРЅРёСЏ Р·Р°РґР°С‡Рё", example = "2025-08-16T12:34:56", accessMode = Schema.AccessMode.READ_ONLY)
    private LocalDateTime updatedAt;
}

