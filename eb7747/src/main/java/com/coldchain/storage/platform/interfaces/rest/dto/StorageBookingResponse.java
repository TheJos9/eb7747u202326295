package com.coldchain.storage.platform.interfaces.rest.dto;
import tools.jackson.annotation.JsonFormat; import java.math.BigDecimal; import java.time.LocalDateTime;
public record StorageBookingResponse(Long id,Long roomId,String customerCode,BigDecimal requestedCapacity,String unit,String bookingStatus,@JsonFormat(pattern="yyyy-MM-dd HH:mm:ss") LocalDateTime requestedAt) {}
