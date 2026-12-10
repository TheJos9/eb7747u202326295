package com.coldchain.storage.platform.shared.domain;

import java.math.BigDecimal;
import java.util.Objects;

public record StorageCapacity(BigDecimal amount, String unit) {
    private static final BigDecimal MAX = new BigDecimal("9999999999999.99");

    public StorageCapacity {
        Objects.requireNonNull(amount, "amount is required");
        Objects.requireNonNull(unit, "unit is required");
        if (amount.signum() < 0) throw new IllegalArgumentException("Capacity cannot be negative");
        if (amount.stripTrailingZeros().scale() > 2) throw new IllegalArgumentException("Capacity supports at most two decimal places");
        if (amount.compareTo(MAX) > 0) throw new IllegalArgumentException("Capacity exceeds DECIMAL(15,2)");
        if (!unit.equals("KG") && !unit.equals("TON")) throw new IllegalArgumentException("Unit must be KG or TON");
        amount = amount.setScale(2);
    }

    public StorageCapacity subtract(StorageCapacity other) {
        Objects.requireNonNull(other, "other capacity is required");
        if (!unit.equals(other.unit)) throw new IllegalArgumentException("Capacity units do not match");
        BigDecimal result = amount.subtract(other.amount);
        if (result.signum() < 0) throw new IllegalArgumentException("Capacity result cannot be negative");
        return new StorageCapacity(result, unit);
    }

    @Override public boolean equals(Object object) {
        return this == object || object instanceof StorageCapacity other
                && amount.compareTo(other.amount) == 0 && unit.equals(other.unit);
    }
    @Override public int hashCode() { return 31 * amount.stripTrailingZeros().hashCode() + unit.hashCode(); }
}
