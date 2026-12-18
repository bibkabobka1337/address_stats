package addressbook.model;

public record AddressRecord(String city, String street, int house, int floor) {
    public static final int MIN_FLOOR = 1;
    public static final int MAX_FLOOR = 5;

    public AddressRecord {
        if (floor < MIN_FLOOR || floor > MAX_FLOOR) {
            throw new IllegalArgumentException(
                    "Этажность должна быть от " + MIN_FLOOR + " до " + MAX_FLOOR + ", получено: " + floor);
        }
    }
}
