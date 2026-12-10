package com.coldchain.storage.platform.storage.infrastructure.persistence.entity;

import com.coldchain.storage.platform.shared.infrastructure.persistence.AuditableEntity;
import com.coldchain.storage.platform.storage.domain.BookingStatus;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity @Table(name="storage_bookings")
public class StorageBookingEntity extends AuditableEntity {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(name="room_id",nullable=false) private Long roomId;
    @Column(name="customer_code",nullable=false,length=6) private String customerCode;
    @Column(name="requested_capacity",nullable=false,precision=15,scale=2) private BigDecimal requestedCapacity;
    @Column(name="capacity_unit",nullable=false,length=3) private String capacityUnit;
    @Enumerated(EnumType.STRING) @Column(name="booking_status",nullable=false,length=20) private BookingStatus bookingStatus;
    @Column(name="requested_at",nullable=false) private LocalDateTime requestedAt;
    protected StorageBookingEntity() {}
    public Long getId(){return id;} public Long getRoomId(){return roomId;} public void setRoomId(Long v){roomId=v;}
    public String getCustomerCode(){return customerCode;} public void setCustomerCode(String v){customerCode=v;}
    public BigDecimal getRequestedCapacity(){return requestedCapacity;} public void setRequestedCapacity(BigDecimal v){requestedCapacity=v;}
    public String getCapacityUnit(){return capacityUnit;} public void setCapacityUnit(String v){capacityUnit=v;}
    public BookingStatus getBookingStatus(){return bookingStatus;} public void setBookingStatus(BookingStatus v){bookingStatus=v;}
    public LocalDateTime getRequestedAt(){return requestedAt;} public void setRequestedAt(LocalDateTime v){requestedAt=v;}
}
