package com.coldchain.storage.platform.storage.application.port;
import com.coldchain.storage.platform.storage.domain.ColdRoom;
import java.util.List; import java.util.Optional;
public interface ColdRoomRepository { Optional<ColdRoom> findById(Long id); List<ColdRoom> findAll(); ColdRoom save(ColdRoom room); long count(); ColdRoom create(ColdRoom room); }
