package com.coldchain.storage.platform.storage.infrastructure.persistence.seed.persistence.adapter;

import com.coldchain.storage.platform.shared.domain.StorageCapacity;
import com.coldchain.storage.platform.storage.application.port.StorageBookingRepository;
import com.coldchain.storage.platform.storage.domain.StorageBooking;
import com.coldchain.storage.platform.storage.infrastructure.persistence.entity.StorageBookingEntity;
import com.coldchain.storage.platform.storage.infrastructure.persistence.repository.StorageBookingJpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public class StorageBookingRepositoryAdapter implements StorageBookingRepository {
    private final StorageBookingJpaRepository jpa;
    public StorageBookingRepositoryAdapter(StorageBookingJpaRepository jpa){this.jpa=jpa;}
    @Override public StorageBooking saveAndFlush(StorageBooking b){StorageBookingEntity e=new StorageBookingEntity();e.setRoomId(b.getRoomId());e.setCustomerCode(b.getCustomerCode());e.setRequestedCapacity(b.getRequestedCapacity().amount());e.setCapacityUnit(b.getRequestedCapacity().unit());e.setBookingStatus(b.getBookingStatus());e.setRequestedAt(b.getRequestedAt());e=jpa.saveAndFlush(e);return new StorageBooking(e.getId(),e.getRoomId(),e.getCustomerCode(),new StorageCapacity(e.getRequestedCapacity(),e.getCapacityUnit()),e.getBookingStatus(),e.getRequestedAt());}
}
