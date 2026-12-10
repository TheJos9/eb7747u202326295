package com.coldchain.storage.platform.storage.application;

import com.coldchain.storage.platform.shared.application.Result;
import com.coldchain.storage.platform.shared.domain.StorageCapacity;
import com.coldchain.storage.platform.storage.application.port.ColdRoomRepository;
import com.coldchain.storage.platform.storage.application.port.StorageBookingRepository;
import com.coldchain.storage.platform.storage.domain.BookingStatus;
import com.coldchain.storage.platform.storage.domain.ColdRoom;
import com.coldchain.storage.platform.storage.domain.StorageBooking;
import com.coldchain.storage.platform.storage.domain.event.StorageBookingCreatedEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class StorageBookingService {
    private final ColdRoomRepository rooms; private final StorageBookingRepository bookings; private final ApplicationEventPublisher events;
    public StorageBookingService(ColdRoomRepository rooms,StorageBookingRepository bookings,ApplicationEventPublisher events){this.rooms=rooms;this.bookings=bookings;this.events=events;}
    @Transactional
    public Result<StorageBooking> create(Long roomId,String customerCode,BigDecimal amount,String unit,LocalDateTime requestedAt){
        boolean writesStarted=false;
        try {
            StorageCapacity capacity=new StorageCapacity(amount,unit);
            StorageBooking candidate=new StorageBooking(null,roomId,customerCode,capacity,BookingStatus.PENDING,requestedAt);
            ColdRoom room=rooms.findById(roomId).orElse(null);
            if(room==null) return Result.failure(404,"room.notFound",null);
            if(!room.isEligibleForBooking()) return Result.failure(409,"room.unavailable",null);
            if(!room.getAvailableCapacity().unit().equals(capacity.unit())) return Result.failure(422,"capacity.unitMismatch",null);
            if(room.getAvailableCapacity().amount().compareTo(capacity.amount())<0) return Result.failure(422,"capacity.insufficient",null);
            writesStarted=true;
            StorageBooking persisted=bookings.saveAndFlush(candidate);
            events.publishEvent(new StorageBookingCreatedEvent(roomId,persisted.getId(),capacity,requestedAt));
            return Result.success(persisted);
        } catch (OptimisticLockingFailureException | jakarta.persistence.OptimisticLockException ex) {
            markRollback(writesStarted); return Result.failure(409,"concurrency.conflict",ex);
        } catch (IllegalArgumentException | IllegalStateException ex) {
            markRollback(writesStarted);
            String detail=ex.getMessage()==null?"":ex.getMessage().toLowerCase(java.util.Locale.ROOT);
            if(detail.contains("unit")) return Result.failure(422,"capacity.unitMismatch",ex);
            if(detail.contains("capacity") || detail.contains("insufficient")) return Result.failure(422,"capacity.insufficient",ex);
            if(detail.contains("unavailable")) return Result.failure(409,"room.unavailable",ex);
            return Result.failure(400,"booking.invalid",ex);
        } catch (RuntimeException ex) {
            markRollback(writesStarted); return Result.failure(500,"error.unexpected",ex);
        }
    }
    private void markRollback(boolean writesStarted){if(writesStarted) TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();}
}
