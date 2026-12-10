package com.coldchain.storage.platform.storage.application;

import com.coldchain.storage.platform.storage.application.port.ColdRoomRepository;
import com.coldchain.storage.platform.storage.domain.ColdRoom;

import java.util.List;

public class ColdRoomQueryService { private final ColdRoomRepository rooms; public ColdRoomQueryService(ColdRoomRepository rooms){this.rooms=rooms;} public List<ColdRoom> findAll(){return rooms.findAll();} }
