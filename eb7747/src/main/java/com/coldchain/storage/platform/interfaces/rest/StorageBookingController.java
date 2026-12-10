package com.coldchain.storage.platform.interfaces.rest;

import com.coldchain.storage.platform.interfaces.rest.dto.*;
import com.coldchain.storage.platform.interfaces.rest.transform.StorageAssembler;
import com.coldchain.storage.platform.shared.application.Result;
import com.coldchain.storage.platform.storage.application.StorageBookingService;
import jakarta.validation.Valid;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Locale;

@RestController
@RequestMapping("/api/v1/storage-bookings")
public class StorageBookingController {
    private final StorageBookingService service;
    private final StorageAssembler assembler;
    private final MessageSource messages;

    public StorageBookingController(StorageBookingService service, StorageAssembler assembler, MessageSource messages) {
        this.service = service;
        this.assembler = assembler;
        this.messages = messages;
    }

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody CreateStorageBookingRequest request, Locale locale) {
        Result<com.coldchain.storage.platform.storage.domain.StorageBooking> result = service.create(
                request.roomId(), request.customerCode(), request.requestedCapacity(), request.unit(), request.requestedAt());
        if (result instanceof Result.Success<?> success) {
            var booking = (com.coldchain.storage.platform.storage.domain.StorageBooking) success.value();
            return ResponseEntity.status(HttpStatus.CREATED).body(assembler.toResponse(booking));
        }
        Result.Failure<?> failure = (Result.Failure<?>) result;
        HttpStatus status = HttpStatus.valueOf(failure.status());
        String message = messages.getMessage(failure.message(), null, failure.message(), locale);
        return ResponseEntity.status(status).body(new ApiErrorResponse(failure.status(), message));
    }
}
