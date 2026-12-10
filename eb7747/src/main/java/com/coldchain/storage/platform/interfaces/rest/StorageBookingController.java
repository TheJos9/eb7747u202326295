package com.coldchain.storage.platform.interfaces.rest;

import com.coldchain.storage.platform.u202312188.interfaces.rest.dto.*;
import com.coldchain.storage.platform.u202312188.interfaces.rest.transform.StorageAssembler;
import com.coldchain.storage.platform.u202312188.shared.application.Result;
import com.coldchain.storage.platform.u202312188.storage.application.StorageBookingService;
import jakarta.validation.Valid;
import org.springframework.context.MessageSource; import org.springframework.http.*; import org.springframework.web.bind.annotation.*;
import java.util.Locale;

@RestController @RequestMapping("/api/v1/storage-bookings")
public class StorageBookingController {
    private final StorageBookingService service; private final StorageAssembler assembler; private final MessageSource messages;
    public StorageBookingController(StorageBookingService service,StorageAssembler assembler,MessageSource messages){this.service=service;this.assembler=assembler;this.messages=messages;}
    @PostMapping public ResponseEntity<?> create(@Valid @RequestBody CreateStorageBookingRequest request,Locale locale){
        Result<com.coldchain.storage.platform.storage.domain.StorageBooking> result=service.create(request.roomId(),request.customerCode(),request.requestedCapacity(),request.unit(),request.requestedAt());
        if(result instanceof Result.Success<?> success) {
            var booking=(com.coldchain.storage.platform.storage.domain.StorageBooking) success.value();
            return ResponseEntity.status(HttpStatus.CREATED).body(assembler.toResponse(booking));
        }
        Result.Failure<?> failure=(Result.Failure<?>)result; HttpStatus status=HttpStatus.valueOf(failure.status());
        return ResponseEntity.status(status).body(new ApiErrorResponse(failure.status(),messages.getMessage(failure.message(),null,failure.message(),locale)));
    }
}
