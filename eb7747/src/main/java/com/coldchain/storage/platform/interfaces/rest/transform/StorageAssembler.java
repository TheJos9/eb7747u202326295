package com.coldchain.storage.platform.interfaces.rest.transform;

import com.coldchain.storage.platform.storage.domain.*;
import com.coldchain.storage.platform.interfaces.rest.dto.*;
import org.springframework.stereotype.Component;

@Component
public class StorageAssembler {
    public ColdRoomResponse toResponse(ColdRoom room){return new ColdRoomResponse(room.getId(),room.getRoomCode(),room.getLocationCode(),room.getAvailableCapacity().amount(),room.getAvailableCapacity().unit(),room.getActiveBookingId(),room.getRoomStatus().name());}
    public StorageBookingResponse toResponse(StorageBooking booking){return new StorageBookingResponse(booking.getId(),booking.getRoomId(),booking.getCustomerCode(),booking.getRequestedCapacity().amount(),booking.getRequestedCapacity().unit(),booking.getBookingStatus().name(),booking.getRequestedAt());}
}
