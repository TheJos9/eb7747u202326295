package com.coldchain.storage.platform.storage.infrastructure.persistence.entity;

import com.coldchain.storage.platform.shared.infrastructure.persistence.AuditableEntity;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity @Table(name="cold_rooms", uniqueConstraints=@UniqueConstraint(name="uk_cold_rooms_room_code",columnNames="room_code"))
public class ColdRoomEntity extends AuditableEntity {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(name="room_code",nullable=false,length=9,unique=true) private String roomCode;
    @Column(name="location_code",nullable=false,length=30) private String locationCode;
    @Column(name="available_capacity",nullable=false,precision=15,scale=2) private BigDecimal availableCapacity;
    @Column(name="capacity_unit",nullable=false,length=3) private String capacityUnit;
    @Column(name="active_booking_id") private Long activeBookingId;
    @Version @Column(name="version",nullable=false) private Long version;
    protected ColdRoomEntity() {}
    public Long getId(){return id;} public String getRoomCode(){return roomCode;} public void setRoomCode(String v){roomCode=v;}
    public String getLocationCode(){return locationCode;} public void setLocationCode(String v){locationCode=v;}
    public BigDecimal getAvailableCapacity(){return availableCapacity;} public void setAvailableCapacity(BigDecimal v){availableCapacity=v;}
    public String getCapacityUnit(){return capacityUnit;} public void setCapacityUnit(String v){capacityUnit=v;}
    public Long getActiveBookingId(){return activeBookingId;} public void setActiveBookingId(Long v){activeBookingId=v;}
    public Long getVersion(){return version;} public void setVersion(Long v){version=v;}
}
