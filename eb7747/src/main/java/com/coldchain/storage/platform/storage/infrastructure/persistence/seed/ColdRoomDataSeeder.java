package com.coldchain.storage.platform.storage.infrastructure.seed;

import com.coldchain.storage.platform.shared.domain.StorageCapacity;
import com.coldchain.storage.platform.storage.application.port.ColdRoomRepository;
import com.coldchain.storage.platform.storage.domain.ColdRoom;
import org.springframework.boot.context.event.ApplicationReadyEvent; import org.springframework.context.event.EventListener; import org.springframework.stereotype.Component;
import java.math.BigDecimal; import java.util.List;

@Component public class ColdRoomDataSeeder {
    private final ColdRoomRepository rooms; public ColdRoomDataSeeder(ColdRoomRepository rooms){this.rooms=rooms;}
    @EventListener(ApplicationReadyEvent.class) public void seed(){if(rooms.count()!=0)return;
        List<ColdRoom> initial=List.of(new ColdRoom(null,"CC-420001","LIM01",new StorageCapacity(new BigDecimal("12000"),"KG"),null),new ColdRoom(null,"CC-420002","LIM02",new StorageCapacity(new BigDecimal("85.5"),"TON"),null),new ColdRoom(null,"CC-420003","LIM03",new StorageCapacity(new BigDecimal("0"),"KG"),null),new ColdRoom(null,"CC-420004","LIM04",new StorageCapacity(new BigDecimal("6450.75"),"KG"),null));
        initial.forEach(rooms::create);
    }
}
