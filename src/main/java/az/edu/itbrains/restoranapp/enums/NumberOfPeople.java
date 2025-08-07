package az.edu.itbrains.restoranapp.enums;

public enum NumberOfPeople {
    BIR_NEFER(1),
    IKI_NEFER(2),
    UC_NEFER(3);

    private final int value;

    NumberOfPeople(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public String getDisplayName() {
        return value + " nəfər";
    }

    public static NumberOfPeople fromValue(int value) {
        for (NumberOfPeople num : NumberOfPeople.values()) {
            if (num.getValue() == value) {
                return num;
            }
        }
        throw new IllegalArgumentException("Invalid number of people: " + value);
    }
}
