package com.pismo.model;

public enum OperationType {

    CASH_PURCHASE(1, -1),
    INSTALLMENT_PURCHASE(2, -1),
    WITHDRAWAL(3, -1),
    PAYMENT(4, 1);

    private final int id;
    private final int multiplier;

    OperationType(int id, int multiplier) {
        this.id = id;
        this.multiplier = multiplier;
    }

    public int getId() {
        return id;
    }

    public int getMultiplier() {
        return multiplier;
    }

    public static OperationType fromId(int id) {
        for (OperationType t : OperationType.values()) {
            if (t.id == id) {
                return t;
            }
        }
        throw new IllegalArgumentException("Invalid operation type: " + id);
    }
}
