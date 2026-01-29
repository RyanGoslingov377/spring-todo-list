package org.example.todolistspringboot.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.todolistspringboot.entity.TaskStatus;

import java.time.LocalDateTime;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaskDtoResponse {

    @Schema(description = "ID Р·Р°РґР°С‡Рё", example = "1")
    private Long id;

    @Schema(description = "РќР°Р·РІР°РЅРёРµ Р·Р°РґР°С‡Рё", example = "РљСѓРїРёС‚СЊ РїСЂРѕРґСѓРєС‚С‹")
    private String title;

    @Schema(description = "РћРїРёСЃР°РЅРёРµ Р·Р°РґР°С‡Рё", example = "РљСѓРїРёС‚СЊ РјРѕР»РѕРєРѕ Рё С…Р»РµР±")
    private String description;

    @Schema(description = "РЎС‚Р°С‚СѓСЃ Р·Р°РґР°С‡Рё", example = "NEW")
    private TaskStatus status;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @Schema(description = "Р”Р°С‚Р° СЃРѕР·РґР°РЅРёСЏ Р·Р°РґР°С‡Рё", example = "2025-08-16T12:34:56", accessMode = Schema.AccessMode.READ_ONLY)
    private LocalDateTime createdAt;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @Schema(description = "Р”Р°С‚Р° РѕР±РЅРѕРІР»РµРЅРёСЏ Р·Р°РґР°С‡Рё", example = "2025-08-16T12:34:56", accessMode = Schema.AccessMode.READ_ONLY)
    private LocalDateTime updatedAt;
}

