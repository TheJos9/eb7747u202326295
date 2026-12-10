package com.coldchain.storage.platform.interfaces.rest.dto;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.math.BigDecimal;
public record ColdRoomResponse(Long id,String roomCode,String locationCode,BigDecimal availableCapacity,String unit,Long activeBookingId,String roomStatus) {}
