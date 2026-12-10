package com.coldchain.storage.platform.storage.infrastructure.persistence.seed.persistence;

import com.coldchain.storage.platform.shared.domain.StorageCapacity;
import com.coldchain.storage.platform.storage.application.port.ColdRoomRepository;
import com.coldchain.storage.platform.storage.domain.ColdRoom;
import com.coldchain.storage.platform.storage.infrastructure.persistence.entity.ColdRoomEntity;
import com.coldchain.storage.platform.storage.infrastructure.persistence.repository.ColdRoomJpaRepository;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class ColdRoomRepositoryAdapter implements ColdRoomRepository {
    private final ColdRoomJpaRepository jpa; private final EntityManager entityManager;
    private final ThreadLocal<Map<Long,Long>> observedVersions=ThreadLocal.withInitial(HashMap::new);
    public ColdRoomRepositoryAdapter(ColdRoomJpaRepository jpa, EntityManager entityManager){this.jpa=jpa;this.entityManager=entityManager;}
    @Override public Optional<ColdRoom> findById(Long id){return jpa.findById(id).map(e->{
        observedVersions.get().put(id,e.getVersion());
        if(TransactionSynchronizationManager.isSynchronizationActive()) TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronization(){
            @Override public void afterCompletion(int status){observedVersions.remove();}
        });
        return toDomain(e);
    });}
    @Override public List<ColdRoom> findAll(){return jpa.findAll().stream().map(this::toDomain).toList();}
    @Override public long count(){return jpa.count();}
    @Override public ColdRoom create(ColdRoom room){ColdRoomEntity e=new ColdRoomEntity();e.setRoomCode(room.getRoomCode());e.setLocationCode(room.getLocationCode());e.setAvailableCapacity(room.getAvailableCapacity().amount());e.setCapacityUnit(room.getAvailableCapacity().unit());e.setActiveBookingId(room.getActiveBookingId());return toDomain(jpa.saveAndFlush(e));}
    @Override public ColdRoom save(ColdRoom room){
        ColdRoomEntity e=jpa.findById(room.getId()).orElseThrow();
        Long original=observedVersions.get().getOrDefault(room.getId(),e.getVersion());
        entityManager.detach(e);
        e.setVersion(original);
        e.setAvailableCapacity(room.getAvailableCapacity().amount());e.setCapacityUnit(room.getAvailableCapacity().unit());e.setActiveBookingId(room.getActiveBookingId());
        ColdRoomEntity merged=entityManager.merge(e);entityManager.flush();observedVersions.get().remove(room.getId());
        if(observedVersions.get().isEmpty()) observedVersions.remove();
        return toDomain(merged);
    }
    private ColdRoom toDomain(ColdRoomEntity e){return new ColdRoom(e.getId(),e.getRoomCode(),e.getLocationCode(),new StorageCapacity(e.getAvailableCapacity(),e.getCapacityUnit()),e.getActiveBookingId());}
}
