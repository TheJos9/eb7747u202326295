package com.coldchain.storage.platform.storage.domain;

import com.coldchain.storage.platform.shared.domain.StorageCapacity;
import java.util.Objects;
import java.util.regex.Pattern;

public class ColdRoom {
    private static final Pattern CODE = Pattern.compile("^CC-\d{6}$");
    private final Long id;
    private final String roomCode;
    private final String locationCode;
    private StorageCapacity availableCapacity;
    private Long activeBookingId;

    public ColdRoom(Long id, String roomCode, String locationCode, StorageCapacity availableCapacity, Long activeBookingId) {
        if (roomCode == null || !CODE.matcher(roomCode).matches()) throw new IllegalArgumentException("Invalid room code");
        if (locationCode == null || locationCode.isBlank()) throw new IllegalArgumentException("Location code is required");
        this.id=id; this.roomCode=roomCode; this.locationCode=locationCode;
        this.availableCapacity=Objects.requireNonNull(availableCapacity); this.activeBookingId=activeBookingId;
    }
    public RoomStatus getRoomStatus() { return availableCapacity.amount().signum()>0 && activeBookingId==null ? RoomStatus.AVAILABLE : RoomStatus.UNAVAILABLE; }
    public boolean isEligibleForBooking() { return getRoomStatus()==RoomStatus.AVAILABLE; }
    public void reserve(Long bookingId, StorageCapacity requested) {
        if (activeBookingId != null && activeBookingId.equals(bookingId)) return;
        if (!isEligibleForBooking()) throw new IllegalStateException("Cold room is unavailable");
        if (!availableCapacity.unit().equals(requested.unit())) throw new IllegalArgumentException("Capacity units do not match");
        availableCapacity=availableCapacity.subtract(requested); activeBookingId=bookingId;
    }
    public Long getId(){return id;} public String getRoomCode(){return roomCode;} public String getLocationCode(){return locationCode;}
    public StorageCapacity getAvailableCapacity(){return availableCapacity;} public Long getActiveBookingId(){return activeBookingId;}
}
