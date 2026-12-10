package platform.coldchain.storage.platform.storage.domain;
import com.coldchain.storage.platform.u202312188.shared.domain.StorageCapacity; import org.junit.jupiter.api.Test; import java.math.BigDecimal; import static org.junit.jupiter.api.Assertions.*;
class ColdRoomTest { @Test void statusIsDerived(){var room=new ColdRoom(1L,"CC-123456","LIM01",new StorageCapacity(new BigDecimal("1"),"KG"),null);assertEquals(RoomStatus.AVAILABLE,room.getRoomStatus());room.reserve(4L,new StorageCapacity(new BigDecimal("1"),"KG"));assertEquals(RoomStatus.UNAVAILABLE,room.getRoomStatus());} }
