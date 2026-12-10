package com.coldchain.storage.platform.interfaces.rest.dto;

import jakarta.validation.constraints.*;
import tools.jackson.annotation.JsonFormat;
import java.math.BigDecimal; import java.time.LocalDateTime;

public record CreateStorageBookingRequest(
        @NotNull @Positive Long roomId,
        @NotBlank @Pattern(regexp="^[A-Z]{3}\d{3}$") String customerCode,
        @NotNull @DecimalMin(value="0.01") BigDecimal requestedCapacity,
        @NotBlank @Pattern(regexp="^(KG|TON)$") String unit,
        @NotNull @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss") LocalDateTime requestedAt
) {}
