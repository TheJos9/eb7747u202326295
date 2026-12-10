package com.coldchain.storage.platform.storage.application.event;

import com.coldchain.storage.platform.storage.application.port.ColdRoomRepository;
import com.coldchain.storage.platform.storage.domain.ColdRoom;
import com.coldchain.storage.platform.storage.domain.event.StorageBookingCreatedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class StorageBookingCreatedEventHandler {
    private final ColdRoomRepository rooms;
    public StorageBookingCreatedEventHandler(ColdRoomRepository rooms){this.rooms=rooms;}
    @EventListener
    public void handle(StorageBookingCreatedEvent event){
        ColdRoom room=rooms.findById(event.roomId()).orElseThrow(()->new IllegalStateException("Cold room no longer exists"));
        if(event.bookingId().equals(room.getActiveBookingId())) return;
        if(!room.isEligibleForBooking()) throw new IllegalStateException("Cold room is unavailable");
        if(!room.getAvailableCapacity().unit().equals(event.requestedCapacity().unit())) throw new IllegalArgumentException("Capacity units do not match");
        room.reserve(event.bookingId(),event.requestedCapacity());
        rooms.save(room);
    }
}
