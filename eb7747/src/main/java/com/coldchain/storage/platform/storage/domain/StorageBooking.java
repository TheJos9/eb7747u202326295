package com.coldchain.storage.platform.storage.domain;

import com.coldchain.storage.platform.shared.domain.StorageCapacity;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Objects;
import java.util.regex.Pattern;

public class StorageBooking {
    private static final Pattern CUSTOMER = Pattern.compile("^[A-Z]{3}\d{3}$");
    private final Long id; private final Long roomId; private final String customerCode;
    private final StorageCapacity requestedCapacity; private final BookingStatus bookingStatus; private final LocalDateTime requestedAt;
    public StorageBooking(Long id, Long roomId, String customerCode, StorageCapacity requestedCapacity, BookingStatus bookingStatus, LocalDateTime requestedAt) {
        if (roomId==null || roomId<=0) throw new IllegalArgumentException("Room id must be positive");
        if (customerCode==null || !CUSTOMER.matcher(customerCode).matches()) throw new IllegalArgumentException("Invalid customer code");
        Objects.requireNonNull(requestedCapacity,"Requested capacity is required");
        if (requestedCapacity.amount().signum()<=0) throw new IllegalArgumentException("Requested capacity must be positive");
        Objects.requireNonNull(requestedAt,"Requested date is required");
        if (requestedAt.isAfter(LocalDateTime.now(ZoneId.of("America/Lima")))) throw new IllegalArgumentException("Requested date cannot be in the future");
        this.id=id; this.roomId=roomId; this.customerCode=customerCode; this.requestedCapacity=requestedCapacity;
        this.bookingStatus=bookingStatus==null?BookingStatus.PENDING:bookingStatus; this.requestedAt=requestedAt;
    }
    public Long getId(){return id;} public Long getRoomId(){return roomId;} public String getCustomerCode(){return customerCode;}
    public StorageCapacity getRequestedCapacity(){return requestedCapacity;} public BookingStatus getBookingStatus(){return bookingStatus;} public LocalDateTime getRequestedAt(){return requestedAt;}
}
