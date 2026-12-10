package platform.coldchain.storage.platform.shared.domain;
import org.junit.jupiter.api.Test; import java.math.BigDecimal; import static org.junit.jupiter.api.Assertions.*;
class StorageCapacityTest {
    @Test void equalityIgnoresScale(){assertEquals(new StorageCapacity(new BigDecimal("1.0"),"KG"),new StorageCapacity(new BigDecimal("1.00"),"KG"));}
    @Test void subtractsWithoutRounding(){assertEquals(new BigDecimal("7.50"),new StorageCapacity(new BigDecimal("10"),"KG").subtract(new StorageCapacity(new BigDecimal("2.5"),"KG")).amount());}
    @Test void rejectsDifferentUnits(){assertThrows(IllegalArgumentException.class,()->new StorageCapacity(new BigDecimal("2"),"KG").subtract(new StorageCapacity(new BigDecimal("1"),"TON")));}
    @Test void rejectsMoreThanTwoSignificantDecimals(){assertThrows(IllegalArgumentException.class,()->new StorageCapacity(new BigDecimal("1.001"),"KG"));}
}
