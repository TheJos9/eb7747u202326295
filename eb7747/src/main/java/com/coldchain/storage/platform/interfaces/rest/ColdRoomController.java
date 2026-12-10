package com.coldchain.storage.platform.interfaces.rest;

import com.coldchain.storage.platform.u202312188.interfaces.rest.dto.ColdRoomResponse;
import com.coldchain.storage.platform.u202312188.interfaces.rest.transform.StorageAssembler;
import com.coldchain.storage.platform.u202312188.storage.application.ColdRoomQueryService;
import org.springframework.http.ResponseEntity; import org.springframework.web.bind.annotation.*; import java.util.List;

@RestController @RequestMapping("/api/v1/cold-rooms")
public class ColdRoomController {
    private final ColdRoomQueryService service; private final StorageAssembler assembler;
    public ColdRoomController(ColdRoomQueryService service,StorageAssembler assembler){this.service=service;this.assembler=assembler;}
    @GetMapping public ResponseEntity<List<ColdRoomResponse>> findAll(){return ResponseEntity.ok(service.findAll().stream().map(assembler::toResponse).toList());}
}
