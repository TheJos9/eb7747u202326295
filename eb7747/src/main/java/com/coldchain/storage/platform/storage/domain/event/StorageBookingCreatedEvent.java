package com.coldchain.storage.platform.storage.domain.event;

import com.coldchain.storage.platform.shared.domain.StorageCapacity;
import java.time.LocalDateTime;

public record StorageBookingCreatedEvent(Long roomId, Long bookingId, StorageCapacity requestedCapacity, LocalDateTime requestedAt) {}
