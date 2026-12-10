package com.coldchain.storage.platform.storage.application.port;
import com.coldchain.storage.platform.storage.domain.StorageBooking;
public interface StorageBookingRepository { StorageBooking saveAndFlush(StorageBooking booking); }
