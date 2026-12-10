package com.coldchain.storage.platform.storage.infrastructure.persistence.repository;
import com.coldchain.storage.platform.storage.infrastructure.persistence.entity.ColdRoomEntity;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ColdRoomJpaRepository extends JpaRepository<ColdRoomEntity,Long> { boolean existsByRoomCode(String roomCode); }
